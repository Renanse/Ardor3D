/**
 * Copyright (c) 2008-2026 Bird Dog Games, Inc.
 *
 * This file is part of Ardor3D.
 *
 * Ardor3D is free software: you can redistribute it and/or modify it
 * under the terms of its license which may be found in the accompanying
 * LICENSE file or at <https://git.io/fjRmv>.
 */

package com.ardor3d.renderer;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.ardor3d.math.Ray3;
import com.ardor3d.math.Vector2;
import com.ardor3d.math.Vector3;

/**
 * Picking through a camera that sits far from the origin and does not look through it. Its view-projection matrix
 * then has a long translation column, which {@link com.ardor3d.math.Matrix4#invert} must not mistake for a matrix that
 * cannot be inverted.
 */
public class TestCameraPicking {

  @Test
  public void testPerspectivePickFarFromOrigin() {
    for (final double d : new double[] {100, 2e4, 1e6, 6.4e6}) {
      final Camera camera = new Camera(1280, 720);
      camera.setFrustumPerspective(60, 1280.0 / 720.0, 1, 10000);
      checkThereAndBack(camera, d);
    }
  }

  @Test
  public void testOrthographicPickFarFromOrigin() {
    for (final double d : new double[] {100, 2e4, 1e6, 6.4e6}) {
      final Camera camera = new Camera(1280, 720);
      camera.setProjectionMode(Camera.ProjectionMode.Orthographic);
      camera.setFrustum(1, 1000, -10, 10, 10, -10);
      checkThereAndBack(camera, d);
    }
  }

  private void checkThereAndBack(final Camera camera, final double d) {
    final Vector3 eye = new Vector3(d, d, d);
    camera.setLocation(eye);
    camera.lookAt(new Vector3(d + 10, d - 3, d + 7), Vector3.UNIT_Y);

    // A point on the line of sight, about 25 units out, carried to the screen and back.
    final Vector3 point = new Vector3(d + 20, d - 6, d + 14);
    final Vector3 screen = camera.getScreenCoordinates(point, null);
    final Vector3 back = camera.getWorldCoordinates(new Vector2(screen.getX(), screen.getY()), screen.getZ(), null);
    // A double resolves about d * 2.2e-16 out there; the depth range takes more digits off.
    assertTrue("at " + d + " the point came back " + back.distance(point) + " away",
        back.distance(point) < Math.max(d, 100) * 1e-9);

    // The ray through the middle of the screen runs along the camera's direction.
    final Ray3 ray = camera.getPickRay(new Vector2(640, 360), false, null);
    assertTrue("at " + d, ray.getDirection().dot(camera.getDirection()) > 1 - 1e-9);
  }
}

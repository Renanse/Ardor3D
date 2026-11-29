/**
 * Copyright (c) 2008-2026 Bird Dog Games, Inc.
 *
 * This file is part of Ardor3D.
 *
 * Ardor3D is free software: you can redistribute it and/or modify it
 * under the terms of its license which may be found in the accompanying
 * LICENSE file or at <https://git.io/fjRmv>.
 */

package com.ardor3d.math.util;

import static org.junit.Assert.*;

import org.junit.Test;

import com.ardor3d.math.Vector3;

public class TestMathUtils {

  @Test
  public void testSphericalRoundTrip() {
    // Y up: already each other's inverse.
    final Vector3 sphere = new Vector3(2, 0.7, 0.3);
    final Vector3 back = MathUtils.cartesianToSpherical(MathUtils.sphericalToCartesian(sphere, null), null);
    assertEquals(2.0, back.getX(), 1e-12);
    assertEquals(0.7, back.getY(), 1e-12);
    assertEquals(0.3, back.getZ(), 1e-12);
  }

  @Test
  public void testSphericalZRoundTrip() {
    // Z up: cartesianZToSpherical must undo sphericalToCartesianZ (radius, azimuth, polar).
    final Vector3 sphere = new Vector3(2, 0.7, 0.3);
    final Vector3 back = MathUtils.cartesianZToSpherical(MathUtils.sphericalToCartesianZ(sphere, null), null);
    assertEquals(2.0, back.getX(), 1e-12);
    assertEquals(0.7, back.getY(), 1e-12);
    assertEquals(0.3, back.getZ(), 1e-12);
  }
}

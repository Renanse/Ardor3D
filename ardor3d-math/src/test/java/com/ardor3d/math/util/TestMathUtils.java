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

  @Test
  public void testNearestPowerOfTwo() {
    for (int k = 0; k <= 30; k++) {
      assertEquals("2^" + k, 1 << k, MathUtils.nearestPowerOfTwo(1 << k));
    }
    for (int n = 2; n <= 100000; n++) {
      final int p = MathUtils.nearestPowerOfTwo(n);
      assertTrue(n + " gave " + p, p >= n && p < 2 * n && MathUtils.isPowerOfTwo(p));
    }
    assertEquals(0, MathUtils.nearestPowerOfTwo(0));
    assertEquals(Integer.MAX_VALUE, MathUtils.nearestPowerOfTwo((1 << 30) + 1));
  }
}

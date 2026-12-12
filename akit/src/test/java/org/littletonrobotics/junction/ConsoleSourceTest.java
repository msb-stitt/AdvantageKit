// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package org.littletonrobotics.junction;

import static org.junit.jupiter.api.Assertions.assertSame;

import java.io.PrintStream;
import org.junit.jupiter.api.Test;

public class ConsoleSourceTest {
  @Test
  void simulatorCloseRestoresBothStreams() throws Exception {
    PrintStream stdout = System.out;
    PrintStream stderr = System.err;
    try {
      new ConsoleSource.Simulator().close();
      assertSame(stdout, System.out);
      assertSame(stderr, System.err);
    } finally {
      System.setOut(stdout);
      System.setErr(stderr);
    }
  }
}

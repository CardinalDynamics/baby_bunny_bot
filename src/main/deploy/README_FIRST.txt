CARDINAL DYNAMICS 6696 — YAGSL BACKUP SWERVE CONFIG (DRAFT / NOT CALIBRATED)

TARGET: WPILib 2026 STABLE + 2026-compatible legacy YAGSL. Do not use 2027 generator.

Copy swerve/ into src/main/deploy/swerve/ in your robot project.

HARDWARE
- WCP XS; NEO drive (Spark MAX); NEO 550 steering (Spark MAX)
- Drive CAN 1/3/5/7, steer CAN 2/4/6/8 in FL/FR/RL/RR order
- ThriftyBot analog encoders on roboRIO Analog In; FL0 FR1 RL2 RR3 PROVISIONAL
- navX2 via USB: navx_usb; id 0
- 23.5 inch square module spacing; ±11.75 inch module positions
- Drive ratio 4.71:1 confirmed; steer 41.25:1 ASSUMED; wheel diameter 3in ASSUMED

MANDATORY BEFORE POWERED TESTS
1. Confirm Analog In channel assignments (0-3) against actual wiring.
2. Confirm 3in wheels and 8-tooth steering pinion/41.25:1 reduction.
3. absoluteEncoderOffset=0 is NOT a real calibration; measure each module offset.
4. All inversion booleans are INITIAL PLACEHOLDERS. Test direction and encoder polarity on blocks.
5. PID gains are generic STARTING values, NOT tuned for WCP XS.
6. Use limited robot-relative controls first and verify gyro orientation before field-relative drive.
7. Verify REVLib, navX and YAGSL vendordep versions match WPILib 2026; compile has NOT been verified.

NOTE: This is a first-pass configuration constructed to the documented legacy schema; not a tested robot deployment.

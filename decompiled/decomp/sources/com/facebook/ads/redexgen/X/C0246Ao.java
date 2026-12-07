package com.facebook.ads.redexgen.X;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0246Ao {
    public static String[] A0M = {"OjKCpSHRaQgRVuqtUlgsb9O8", "00OaDgM7p4igg1vHbesCR74DVTlAeC7z", "TzmlGabo8AOjcKFjChfq2OdnE6jP", "eUJX5SGKEEZf9vIFl", "j2zFnhkJHUredpBjDjfUiogYLN6sD6KJ", "gWZYAfYL2BaqEY2VQTncveV2", "fwiYKc5SQMrWihGSp5I7vQU09P9mYkrS", "9p8sUcgEmhCbeCaZ4cFvJcsv2VoCKNVu"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public short[] A0A;
    public short[] A0B;
    public short[] A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final short[] A0L;

    public C0246Ao(int r3, int r4, float f, float f2, int r7) {
        this.A0H = r3;
        this.A0G = r4;
        this.A0F = f;
        this.A0D = f2;
        this.A0E = r3 / r7;
        this.A0K = r3 / 400;
        int r0 = r3 / 65;
        this.A0I = r0;
        int r1 = r0 * 2;
        this.A0J = r1;
        this.A0L = new short[r1];
        this.A0A = new short[r1 * r4];
        this.A0B = new short[r1 * r4];
        this.A0C = new short[r1 * r4];
    }

    private int A00(int r3) {
        int r1 = Math.min(this.A0J, this.A09);
        A0D(this.A0A, r3, r1);
        int frameCount = this.A09;
        this.A09 = frameCount - r1;
        return r1;
    }

    private int A01(short[] sArr, int r9) {
        int minP;
        int period;
        int r6 = this.A0H;
        int r7 = r6 > 4000 ? r6 / 4000 : 1;
        int skip = this.A0G;
        if (skip == 1 && r7 == 1) {
            int r1 = this.A0K;
            int skip2 = this.A0I;
            minP = A04(sArr, r9, r1, skip2);
        } else {
            A0E(sArr, r9, r7);
            short[] sArr2 = this.A0L;
            int r2 = this.A0K / r7;
            int skip3 = this.A0I;
            minP = A04(sArr2, 0, r2, skip3 / r7);
            if (r7 != 1) {
                int minP2 = minP * r7;
                int skip4 = r7 * 4;
                int period2 = minP2 - skip4;
                int r3 = (r7 * 4) + minP2;
                int skip5 = this.A0K;
                if (period2 < skip5) {
                    period2 = this.A0K;
                }
                int skip6 = this.A0I;
                if (r3 > skip6) {
                    r3 = this.A0I;
                }
                int skip7 = this.A0G;
                if (skip7 == 1) {
                    minP = A04(sArr, r9, period2, r3);
                } else {
                    A0E(sArr, r9, 1);
                    minP = A04(this.A0L, 0, period2, r3);
                }
            }
        }
        int r5 = this.A02;
        int maxP = this.A01;
        String[] strArr = A0M;
        String str = strArr[5];
        String str2 = strArr[0];
        int period3 = str.length();
        int skip8 = str2.length();
        if (period3 != skip8) {
            throw new RuntimeException();
        }
        A0M[1] = "8bhQeTnLevaZP1Rdp3IHUAHszuXZY5fw";
        if (A0F(r5, maxP)) {
            period = this.A08;
        } else {
            period = minP;
        }
        int skip9 = this.A02;
        this.A07 = skip9;
        this.A08 = minP;
        return period;
    }

    private int A02(short[] sArr, int r15, float f, int r17) {
        int r5;
        if (f < 0.5f) {
            r5 = (int) ((r17 * f) / (1.0f - f));
        } else {
            r5 = r17;
            int newFrameCount = (int) ((r17 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            this.A09 = newFrameCount;
        }
        int newFrameCount2 = r17 + r5;
        short[] sArrA0G = A0G(this.A0B, this.A05, newFrameCount2);
        this.A0B = sArrA0G;
        int r3 = this.A0G;
        int newFrameCount3 = this.A05;
        System.arraycopy(sArr, r15 * r3, sArrA0G, newFrameCount3 * r3, r3 * r17);
        A0C(r5, this.A0G, this.A0B, this.A05 + r17, sArr, r15 + r17, sArr, r15);
        int newFrameCount4 = this.A05;
        this.A05 = newFrameCount4 + r17 + r5;
        return r5;
    }

    private int A03(short[] sArr, int r12, float f, int r14) {
        int newFrameCount;
        if (f >= 2.0f) {
            newFrameCount = (int) (r14 / (f - 1.0f));
        } else {
            this.A09 = (int) ((r14 * (2.0f - f)) / (f - 1.0f));
            newFrameCount = r14;
        }
        short[] sArr2 = this.A0B;
        int newFrameCount2 = this.A05;
        short[] sArrA0G = A0G(sArr2, newFrameCount2, newFrameCount);
        this.A0B = sArrA0G;
        A0C(newFrameCount, this.A0G, sArrA0G, this.A05, sArr, r12, sArr, r12 + r14);
        int newFrameCount3 = this.A05;
        this.A05 = newFrameCount3 + newFrameCount;
        return newFrameCount;
    }

    private int A04(short[] sArr, int r10, int r11, int r12) {
        int r7 = 0;
        int r6 = 255;
        int period = 1;
        int maxDiff = 0;
        int bestPeriod = this.A0G;
        int r13 = r10 * bestPeriod;
        while (r11 <= r12) {
            int diff = 0;
            for (int minDiff = 0; minDiff < r11; minDiff++) {
                int bestPeriod2 = r13 + minDiff;
                short s = sArr[bestPeriod2];
                int bestPeriod3 = r13 + r11;
                int worstPeriod = s - sArr[bestPeriod3 + minDiff];
                int bestPeriod4 = Math.abs(worstPeriod);
                diff += bestPeriod4;
            }
            int worstPeriod2 = diff * r7;
            int bestPeriod5 = period * r11;
            if (worstPeriod2 < bestPeriod5) {
                period = diff;
                r7 = r11;
            }
            int worstPeriod3 = diff * r6;
            int bestPeriod6 = maxDiff * r11;
            if (worstPeriod3 > bestPeriod6) {
                maxDiff = diff;
                r6 = r11;
            }
            r11++;
        }
        this.A02 = period / r7;
        this.A01 = maxDiff / r6;
        return r7;
    }

    private short A05(short[] sArr, int r8, int r9, int r10) {
        short s = sArr[r8];
        short s2 = sArr[this.A0G + r8];
        int rightPosition = this.A03 * r9;
        int r0 = this.A04;
        int r1 = r0 * r10;
        int position = (r0 + 1) * r10;
        int r2 = position - rightPosition;
        int position2 = position - r1;
        short left = (short) (((r2 * s) + ((position2 - r2) * s2)) / position2);
        return left;
    }

    private void A06() {
        int r6 = this.A05;
        float f = this.A0F;
        float f2 = this.A0D;
        float f3 = f / f2;
        float f4 = this.A0E * f2;
        if (f3 > 1.00001d || f3 < 0.99999d) {
            A07(f3);
        } else {
            A0D(this.A0A, 0, this.A00);
            this.A00 = 0;
        }
        if (f4 != 1.0f) {
            A08(f4, r6);
        }
    }

    private void A07(float f) {
        int frameCount;
        if (this.A00 < this.A0J) {
            return;
        }
        int r7 = this.A00;
        int r6 = 0;
        do {
            int frameCount2 = this.A09;
            if (frameCount2 > 0) {
                int frameCount3 = A00(r6);
                r6 += frameCount3;
            } else {
                int r5 = A01(this.A0A, r6);
                if (f > 1.0d) {
                    int frameCount4 = A03(this.A0A, r6, f, r5);
                    r6 += frameCount4 + r5;
                } else {
                    int frameCount5 = A02(this.A0A, r6, f, r5);
                    r6 += frameCount5;
                }
            }
            frameCount = this.A0J;
        } while (frameCount + r6 <= r7);
        A0B(r6);
    }

    private void A08(float f, int r11) {
        int r3;
        int r4;
        if (this.A05 == r11) {
            return;
        }
        int r7 = (int) (this.A0H / f);
        int r6 = this.A0H;
        while (true) {
            if (r7 <= 16384 && r6 <= 16384) {
                break;
            }
            r7 /= 2;
            r6 /= 2;
        }
        A09(r11);
        int r8 = 0;
        while (true) {
            int oldSampleRate = this.A06;
            int newSampleRate = oldSampleRate - 1;
            if (r8 < newSampleRate) {
                while (true) {
                    r3 = this.A04;
                    if (A0M[1].charAt(13) != 49) {
                        throw new RuntimeException();
                    }
                    A0M[3] = "26TQ7N8S6PTfGLZ92";
                    int oldSampleRate2 = (r3 + 1) * r7;
                    r4 = this.A03;
                    int newSampleRate2 = r4 * r6;
                    if (oldSampleRate2 > newSampleRate2) {
                        short[] sArr = this.A0B;
                        int newSampleRate3 = this.A05;
                        this.A0B = A0G(sArr, newSampleRate3, 1);
                        int i = 0;
                        while (true) {
                            int r5 = this.A0G;
                            String[] strArr = A0M;
                            String str = strArr[7];
                            String str2 = strArr[4];
                            int oldSampleRate3 = str.charAt(8);
                            int newSampleRate4 = str2.charAt(8);
                            if (oldSampleRate3 == newSampleRate4) {
                                A0M[2] = "aOt6eVUEyRCtQxkUrkKyixjvz9Bn1k7";
                                if (i >= r5) {
                                    break;
                                }
                                this.A0B[(this.A05 * r5) + i] = A05(this.A0C, (r5 * r8) + i, r6, r7);
                                i++;
                            } else {
                                A0M[3] = "VbKq7NM7PdmAUrole";
                                if (i >= r5) {
                                    break;
                                }
                                this.A0B[(this.A05 * r5) + i] = A05(this.A0C, (r5 * r8) + i, r6, r7);
                                i++;
                            }
                        }
                        int newSampleRate5 = this.A03;
                        this.A03 = newSampleRate5 + 1;
                        int newSampleRate6 = this.A05;
                        this.A05 = newSampleRate6 + 1;
                    }
                }
                int newSampleRate7 = r3 + 1;
                this.A04 = newSampleRate7;
                if (newSampleRate7 == r6) {
                    String[] strArr2 = A0M;
                    String str3 = strArr2[5];
                    String str4 = strArr2[0];
                    int oldSampleRate4 = str3.length();
                    int newSampleRate8 = str4.length();
                    if (oldSampleRate4 != newSampleRate8) {
                        throw new RuntimeException();
                    }
                    A0M[6] = "dm69MZtNxJx8v5BsJDIKlnc92CG6PQ3Q";
                    this.A04 = 0;
                    HI.A04(r4 == r7);
                    this.A03 = 0;
                }
                r8++;
            } else {
                A0A(oldSampleRate - 1);
                return;
            }
        }
    }

    private void A09(int r7) {
        int r5 = this.A05 - r7;
        short[] sArr = this.A0C;
        int frameCount = this.A06;
        short[] sArrA0G = A0G(sArr, frameCount, r5);
        this.A0C = sArrA0G;
        short[] sArr2 = this.A0B;
        int r2 = this.A0G;
        int frameCount2 = this.A06;
        System.arraycopy(sArr2, r7 * r2, sArrA0G, frameCount2 * r2, r2 * r5);
        this.A05 = r7;
        int frameCount3 = this.A06;
        this.A06 = frameCount3 + r5;
    }

    private void A0A(int r5) {
        if (r5 == 0) {
            return;
        }
        short[] sArr = this.A0C;
        int r0 = this.A0G;
        System.arraycopy(sArr, r5 * r0, sArr, 0, (this.A06 - r5) * r0);
        this.A06 -= r5;
    }

    private void A0B(int r5) {
        int r3 = this.A00 - r5;
        short[] sArr = this.A0A;
        int r1 = this.A0G;
        System.arraycopy(sArr, r5 * r1, sArr, 0, r1 * r3);
        this.A00 = r3;
    }

    public static void A0C(int r7, int r8, short[] sArr, int r10, short[] sArr2, int r12, short[] sArr3, int r14) {
        for (int r5 = 0; r5 < r8; r5++) {
            int r6 = (r10 * r8) + r5;
            int t = (r14 * r8) + r5;
            int d = (r12 * r8) + r5;
            for (int u = 0; u < r7; u++) {
                int i = r7 - u;
                int o = sArr2[d] * i;
                int i2 = sArr3[t] * u;
                sArr[r6] = (short) ((o + i2) / r7);
                r6 += r8;
                d += r8;
                t += r8;
            }
        }
    }

    private void A0D(short[] sArr, int r5, int r6) {
        short[] sArrA0G = A0G(this.A0B, this.A05, r6);
        this.A0B = sArrA0G;
        int r1 = this.A0G;
        System.arraycopy(sArr, r5 * r1, sArrA0G, this.A05 * r1, r1 * r6);
        this.A05 += r6;
    }

    private void A0E(short[] sArr, int r8, int r9) {
        int r5 = this.A0J / r9;
        int frameCount = this.A0G;
        int j = frameCount * r9;
        int r10 = r8 * frameCount;
        for (int value = 0; value < r5; value++) {
            int samplesPerValue = 0;
            for (int i = 0; i < j; i++) {
                samplesPerValue += sArr[(value * j) + r10 + i];
            }
            this.A0L[value] = (short) (samplesPerValue / j);
        }
    }

    private boolean A0F(int r4, int r5) {
        if (r4 == 0 || this.A08 == 0 || r5 > r4 * 3 || r4 * 2 <= this.A07 * 3) {
            return false;
        }
        return true;
    }

    private short[] A0G(short[] sArr, int r4, int r5) {
        int length = sArr.length;
        int r1 = this.A0G;
        int currentCapacityFrames = length / r1;
        if (r4 + r5 <= currentCapacityFrames) {
            return sArr;
        }
        return Arrays.copyOf(sArr, r1 * (((currentCapacityFrames * 3) / 2) + r5));
    }

    public final int A0H() {
        return this.A05;
    }

    public final void A0I() {
        this.A00 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A09 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0J() {
        int r3;
        int r6 = this.A00;
        float f = this.A0F;
        float f2 = this.A0D;
        float r = f / f2;
        float f3 = this.A0E * f2;
        int r5 = this.A05;
        float s = r6;
        int remainingFrameCount = this.A06;
        int r7 = r5 + ((int) ((((s / r) + remainingFrameCount) / f3) + 0.5f));
        short[] sArr = this.A0A;
        int r1 = this.A00;
        int remainingFrameCount2 = this.A0J;
        this.A0A = A0G(sArr, r1, (remainingFrameCount2 * 2) + r6);
        int xSample = 0;
        while (true) {
            r3 = this.A0J;
            int remainingFrameCount3 = r3 * 2;
            int r2 = this.A0G;
            if (xSample >= remainingFrameCount3 * r2) {
                break;
            }
            this.A0A[(r2 * r6) + xSample] = 0;
            xSample++;
        }
        int remainingFrameCount4 = r3 * 2;
        this.A00 += remainingFrameCount4;
        A06();
        int remainingFrameCount5 = this.A05;
        if (remainingFrameCount5 > r7) {
            this.A05 = r7;
        }
        this.A00 = 0;
        this.A09 = 0;
        this.A06 = 0;
    }

    public final void A0K(ShortBuffer shortBuffer) {
        int r4 = Math.min(shortBuffer.remaining() / this.A0G, this.A05);
        shortBuffer.put(this.A0B, 0, this.A0G * r4);
        int r2 = this.A05 - r4;
        this.A05 = r2;
        short[] sArr = this.A0B;
        int framesToRead = this.A0G;
        System.arraycopy(sArr, r4 * framesToRead, sArr, 0, r2 * framesToRead);
    }

    public final void A0L(ShortBuffer shortBuffer) {
        int r4 = shortBuffer.remaining();
        int framesToWrite = this.A0G;
        int r5 = r4 / framesToWrite;
        short[] sArrA0G = A0G(this.A0A, this.A00, r5);
        this.A0A = sArrA0G;
        int bytesToWrite = this.A00;
        shortBuffer.get(sArrA0G, bytesToWrite * this.A0G, ((framesToWrite * r5) * 2) / 2);
        this.A00 += r5;
        A06();
    }
}

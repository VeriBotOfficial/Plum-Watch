package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CK {
    public static byte[] A00;
    public static String[] A01 = {"bdaFL9zMZ", "I63pCoSBBbO7fDlHhIa7BrZ6Ava1cIF3", "x5nJfB3W8HSDeHix", "yyLZDQNtNFC811gZWNvs8tiPSoT", "kE4kWLsRx96QKHczqOKboI9lp", "rJUZcTDeN", "z735Hr0viTdtcy9jRTmcNapxWooAX9zU", "rl5X7GmnpjWHRCYLou0FtooQfFV"};
    public static final int[] A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[0].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[3] = "MWn";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] - r6) - 122);
            if (A01[7].length() == 12) {
                throw new RuntimeException();
            }
            A01[7] = "KMAr4";
            r7++;
        }
    }

    public static void A01() {
        A00 = new byte[]{-44, 8, -45, 2, 25, 77, 24, 72, -8, 44, 42, -5, 22, 74, 74, 25, -49, 3, 12, -20, 32, 43, -17, 14, 66, 78, 17, -42, -67, -54, -87, 63, 38, 72, 18, 63, 38, 72, 66, -41, -35, -40, -32, 4, 25, 6, -44, 19, -31, 35, -51, 27, 24, 41, -28, 12, 26, 7, -43, 23, 33, 29, -32, 55, 65, 61, 1, 62, 72, 68, 9, -9, 1, -3, -61, 9, 19, 15, -42, 40, 50, 46, 44, 14, 7, 7, 12, 24, 27, -33, -36, 97, 100, 40, 38, -10, -7, -91, -91};
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x010f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A05(InterfaceC0259Bb interfaceC0259Bb, boolean z) throws InterruptedException, IOException {
        boolean z2;
        long jA7B = interfaceC0259Bb.A7B();
        long j = 4096;
        long j2 = -1;
        if (jA7B != -1 && jA7B <= 4096) {
            j = jA7B;
        }
        int r12 = (int) j;
        C0394Hh c0394Hh = new C0394Hh(64);
        int r8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (r8 >= r12) {
                z2 = false;
                break;
            }
            int r7 = 8;
            c0394Hh.A0W(8);
            interfaceC0259Bb.ADl(c0394Hh.A00, 0, 8);
            long jA0M = c0394Hh.A0M();
            int r6 = c0394Hh.A08();
            if (jA0M == 1) {
                r7 = 16;
                interfaceC0259Bb.ADl(c0394Hh.A00, 8, 8);
                if (A01[3].length() == 21) {
                    throw new RuntimeException();
                }
                A01[3] = "x";
                c0394Hh.A0X(16);
                jA0M = c0394Hh.A0N();
            } else if (jA0M == 0) {
                long jA7B2 = interfaceC0259Bb.A7B();
                if (jA7B2 != j2) {
                    jA0M = (jA7B2 - interfaceC0259Bb.A7a()) + ((long) 8);
                }
            }
            if (jA0M < r7) {
                if (A01[6].length() != 14) {
                    A01[6] = "xNdZT7PF3cfE5U51qI7qEUy5Bn2I1n4";
                    return false;
                }
                A01[6] = "uC";
                return false;
            }
            r8 += r7;
            if (r6 != C1.A0k) {
                if (r6 == C1.A0j) {
                    z2 = false;
                } else if (r6 == C1.A0n) {
                    z2 = false;
                } else {
                    if ((((long) r8) + jA0M) - ((long) r7) >= r12) {
                        z2 = false;
                        break;
                    }
                    int r2 = (int) (jA0M - ((long) r7));
                    r8 += r2;
                    if (r6 == C1.A0V) {
                        if (r2 < 8) {
                            return false;
                        }
                        c0394Hh.A0W(r2);
                        interfaceC0259Bb.ADl(c0394Hh.A00, 0, r2);
                        int r4 = r2 / 4;
                        for (int r3 = 0; r3 < r4; r3++) {
                            if (A01[3].length() != 21) {
                                String[] strArr = A01;
                                strArr[2] = "gohG7oAKJXd788dq";
                                strArr[4] = "s0tItg43zYN2kAKL8Ko7hXkhv";
                                if (r3 != 1) {
                                    if (A02(c0394Hh.A08())) {
                                        z3 = true;
                                        break;
                                    }
                                } else {
                                    if (A01[7].length() != 12) {
                                        throw new RuntimeException();
                                    }
                                    A01[7] = "X5YHVW4uSpKOduvkf9RISQBbBxib";
                                    c0394Hh.A0Z(4);
                                }
                            } else {
                                if (r3 != 1) {
                                    if (A02(c0394Hh.A08())) {
                                        z3 = true;
                                        break;
                                    }
                                } else {
                                    if (A01[7].length() != 12) {
                                        throw new RuntimeException();
                                    }
                                    A01[7] = "X5YHVW4uSpKOduvkf9RISQBbBxib";
                                    c0394Hh.A0Z(4);
                                }
                            }
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (r2 != 0) {
                        interfaceC0259Bb.A3S(r2);
                    }
                    j2 = -1;
                }
                z4 = true;
                break;
            }
            j2 = -1;
        }
        if (z3 && z == z4) {
            return true;
        }
        return z2;
    }

    static {
        A01();
        A02 = new int[]{C0409Hx.A08(A00(79, 4, 69)), C0409Hx.A08(A00(59, 4, 52)), C0409Hx.A08(A00(63, 4, 84)), C0409Hx.A08(A00(67, 4, 91)), C0409Hx.A08(A00(71, 4, 20)), C0409Hx.A08(A00(75, 4, 38)), C0409Hx.A08(A00(43, 4, 41)), C0409Hx.A08(A00(55, 4, 42)), C0409Hx.A08(A00(51, 4, 57)), C0409Hx.A08(A00(87, 4, 49)), C0409Hx.A08(A00(91, 4, 122)), C0409Hx.A08(A00(0, 4, 39)), C0409Hx.A08(A00(4, 4, 108)), C0409Hx.A08(A00(19, 4, 63)), C0409Hx.A08(A00(23, 4, 97)), C0409Hx.A08(A00(8, 4, 75)), C0409Hx.A08(A00(12, 4, 105)), C0409Hx.A08(A00(31, 4, 120)), C0409Hx.A08(A00(27, 4, 15)), C0409Hx.A08(A00(47, 4, 51)), C0409Hx.A08(A00(83, 4, 41)), C0409Hx.A08(A00(35, 4, 120)), C0409Hx.A08(A00(95, 4, 11)), C0409Hx.A08(A00(39, 4, 16))};
    }

    public static boolean A02(int r6) {
        if ((r6 >>> 8) == C0409Hx.A08(A00(16, 3, 34))) {
            return true;
        }
        for (int r0 : A02) {
            if (r0 == r6) {
                return true;
            }
        }
        return false;
    }

    public static boolean A03(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        return A05(interfaceC0259Bb, true);
    }

    public static boolean A04(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        return A05(interfaceC0259Bb, false);
    }
}

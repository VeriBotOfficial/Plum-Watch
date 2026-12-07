package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4L {
    public static String[] A01 = {"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    public final C4K A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private int A00(List<C00943x> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).A00 != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A05(List<C00943x> list) {
        while (true) {
            int r1 = A00(list);
            if (r1 == -1) {
                return;
            } else {
                A01(list, r1, r1 + 1);
            }
        }
    }

    public C4L(C4K c4k) {
        this.A00 = c4k;
    }

    private void A01(List<C00943x> list, int r8, int r9) {
        C00943x c00943x = list.get(r8);
        C00943x c00943x2 = list.get(r9);
        switch (c00943x2.A00) {
            case 1:
                A02(list, r8, c00943x, r9, c00943x2);
                break;
            case 2:
                A03(list, r8, c00943x, r9, c00943x2);
                break;
            case 4:
                A04(list, r8, c00943x, r9, c00943x2);
                break;
        }
    }

    private void A02(List<C00943x> list, int r5, C00943x c00943x, int r7, C00943x c00943x2) {
        int r2 = 0;
        int r1 = c00943x.A01;
        int offset = c00943x2.A02;
        if (r1 < offset) {
            r2 = 0 - 1;
        }
        int r3 = c00943x.A02;
        int offset2 = c00943x2.A02;
        if (r3 < offset2) {
            r2++;
        }
        int r4 = c00943x2.A02;
        int offset3 = c00943x.A02;
        if (r4 <= offset3) {
            int r6 = c00943x.A02;
            int offset4 = c00943x2.A01;
            c00943x.A02 = r6 + offset4;
        }
        int r8 = c00943x2.A02;
        int offset5 = c00943x.A01;
        if (r8 <= offset5) {
            int r9 = c00943x.A01;
            int offset6 = c00943x2.A01;
            c00943x.A01 = r9 + offset6;
        }
        int offset7 = c00943x2.A02;
        c00943x2.A02 = offset7 + r2;
        list.set(r5, c00943x2);
        list.set(r7, c00943x);
    }

    private final void A03(List<C00943x> list, int r10, C00943x c00943x, int r12, C00943x c00943x2) {
        boolean z;
        C00943x c00943xAAI = null;
        boolean z2 = false;
        if (c00943x.A02 < c00943x.A01) {
            z = false;
            if (c00943x2.A02 == c00943x.A02 && c00943x2.A01 == c00943x.A01 - c00943x.A02) {
                z2 = true;
            }
        } else {
            z = true;
            if (c00943x2.A02 == c00943x.A01 + 1) {
                int remaining = c00943x2.A01;
                if (remaining == c00943x.A02 - c00943x.A01) {
                    z2 = true;
                }
            }
        }
        if (c00943x.A01 < c00943x2.A02) {
            c00943x2.A02--;
        } else {
            int remaining2 = c00943x.A01;
            if (remaining2 < c00943x2.A02 + c00943x2.A01) {
                c00943x2.A01--;
                c00943x.A00 = 2;
                c00943x.A01 = 1;
                int remaining3 = c00943x2.A01;
                if (A01[6].length() == 11) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
                strArr[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
                if (remaining3 == 0) {
                    list.remove(r12);
                    this.A00.AEJ(c00943x2);
                    return;
                }
                return;
            }
        }
        if (c00943x.A02 <= c00943x2.A02) {
            c00943x2.A02++;
        } else if (c00943x.A02 < c00943x2.A02 + c00943x2.A01) {
            int remaining4 = (c00943x2.A02 + c00943x2.A01) - c00943x.A02;
            c00943xAAI = this.A00.AAI(2, c00943x.A02 + 1, remaining4, null);
            c00943x2.A01 = c00943x.A02 - c00943x2.A02;
        }
        if (z2) {
            list.set(r10, c00943x2);
            list.remove(r12);
            this.A00.AEJ(c00943x);
            return;
        }
        if (z) {
            if (c00943xAAI != null) {
                if (c00943x.A02 > c00943xAAI.A02) {
                    c00943x.A02 -= c00943xAAI.A01;
                }
                if (c00943x.A01 > c00943xAAI.A02) {
                    c00943x.A01 -= c00943xAAI.A01;
                }
            }
            if (c00943x.A02 > c00943x2.A02) {
                c00943x.A02 -= c00943x2.A01;
            }
            if (c00943x.A01 > c00943x2.A02) {
                c00943x.A01 -= c00943x2.A01;
            }
        } else {
            if (c00943xAAI != null) {
                if (c00943x.A02 >= c00943xAAI.A02) {
                    c00943x.A02 -= c00943xAAI.A01;
                }
                if (c00943x.A01 >= c00943xAAI.A02) {
                    c00943x.A01 -= c00943xAAI.A01;
                }
            }
            if (c00943x.A02 >= c00943x2.A02) {
                c00943x.A02 -= c00943x2.A01;
            }
            if (c00943x.A01 >= c00943x2.A02) {
                c00943x.A01 -= c00943x2.A01;
            }
        }
        list.set(r10, c00943x2);
        String[] strArr2 = A01;
        if (strArr2[1].charAt(7) == strArr2[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A01;
        strArr3[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        strArr3[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (c00943x.A02 != c00943x.A01) {
            list.set(r12, c00943x);
        } else {
            list.remove(r12);
        }
        if (c00943xAAI != null) {
            list.add(r10, c00943xAAI);
        }
    }

    private final void A04(List<C00943x> list, int r10, C00943x c00943x, int r12, C00943x c00943x2) {
        C00943x c00943xAAI = null;
        C00943x c00943xAAI2 = null;
        if (c00943x.A01 < c00943x2.A02) {
            c00943x2.A02--;
        } else {
            int remaining = c00943x.A01;
            if (remaining < c00943x2.A02 + c00943x2.A01) {
                c00943x2.A01--;
                c00943xAAI = this.A00.AAI(4, c00943x.A02, 1, c00943x2.A03);
            }
        }
        if (c00943x.A02 <= c00943x2.A02) {
            c00943x2.A02++;
        } else if (c00943x.A02 < c00943x2.A02 + c00943x2.A01) {
            int r7 = (c00943x2.A02 + c00943x2.A01) - c00943x.A02;
            c00943xAAI2 = this.A00.AAI(4, c00943x.A02 + 1, r7, c00943x2.A03);
            c00943x2.A01 -= r7;
        }
        list.set(r12, c00943x);
        if (c00943x2.A01 > 0) {
            list.set(r10, c00943x2);
        } else {
            list.remove(r10);
            this.A00.AEJ(c00943x2);
        }
        if (c00943xAAI != null) {
            list.add(r10, c00943xAAI);
        }
        if (c00943xAAI2 != null) {
            list.add(r10, c00943xAAI2);
        }
    }
}

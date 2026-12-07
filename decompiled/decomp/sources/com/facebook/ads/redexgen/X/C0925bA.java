package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0925bA implements AnonymousClass00 {
    public static byte[] A09;
    public static String[] A0A = {"2hmAfzTadn", "1uDqsMr9wv4o5ZghfCOZg4FuDp7sllqp", "nT1KYDstdBBAZ5nN", "UVqk4rMzzgqbiyaJgpoGMOUy0jQCoEBq", "ewXxsmpHr", "rT44HeCpkJQ", "C3kiv90mrVS0BL1BSM5Dfu9lHf0n3Csl", "grgxNBq6hb"};
    public static final String A0B;
    public final int A00;
    public final int A01;
    public final AnonymousClass08 A02;
    public final C0L A04;
    public final C7S A05;
    public final boolean A08;
    public final Map<String, File> A06 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Semaphore> A07 = new HashMap();
    public final C0A A03 = new C0A();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0106: INVOKE 
  (r9v1 ?? I:com.facebook.ads.redexgen.X.0L)
  (r10 I:java.lang.String)
  (r11 I:int)
  (r12 I:java.lang.String)
  (r13 I:java.lang.Long)
  (r14 I:java.lang.Long)
  (r15 I:com.facebook.ads.redexgen.X.06)
 INTERFACE call: com.facebook.ads.redexgen.X.0L.AEH(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:40:0x00fb */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0120: INVOKE 
  (r9v0 ?? I:com.facebook.ads.redexgen.X.0L)
  (r10 I:java.lang.String)
  (r11 I:int)
  (r12 I:java.lang.String)
  (r13 I:java.lang.Long)
  (r14 I:java.lang.Long)
  (r15 I:com.facebook.ads.redexgen.X.06)
 INTERFACE call: com.facebook.ads.redexgen.X.0L.AEH(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:46:0x0115 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0105: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:40:0x00fb */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x011f: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:46:0x0115 */
    private File A02(AnonymousClass06 anonymousClass06, String str, String str2, int r20, AnonymousClass09 anonymousClass09) throws Throwable {
        AnonymousClass06 anonymousClass07;
        String strAEH;
        AnonymousClass06 anonymousClass08;
        String strAEH2;
        C0921b6 c0921b6;
        String strA03 = A03(222, 22, 68);
        try {
            String str3 = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(A01(this.A05), str2);
            C0921b6 c0921b7 = new C0921b6(file, new FU(IP.A0N(this.A05)));
            if (c0921b7.A09()) {
                if (this.A08) {
                    String str4 = A03(49, 22, 106) + c0921b7.A00.getName();
                }
                this.A06.put(str3, file);
                c0921b7.A06();
                this.A04.AEI(str3, true, anonymousClass06);
                return file;
            }
            if (this.A08) {
                String str5 = A03(71, 26, 117) + c0921b7.A00.getName();
            }
            if (!anonymousClass09.A04()) {
                return null;
            }
            this.A04.AEI(str3, false, anonymousClass06);
            int r12 = 0;
            while (r12 < this.A00) {
                try {
                    str3 = str3;
                    c0921b6 = c0921b7;
                    try {
                        A05(this.A05, c0921b7, str3, r20, r12, jCurrentTimeMillis);
                        int r8 = c0921b6.A03();
                        c0921b6.A06();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        anonymousClass09.A00().A4R(file, this.A04);
                        this.A06.put(str3, file);
                        this.A04.AEH(str3, 2112, null, Long.valueOf(r8), Long.valueOf(jCurrentTimeMillis2), anonymousClass06);
                        return file;
                    } catch (C0H e) {
                        e = e;
                        if (r12 == this.A00 - 1) {
                            A06(c0921b6);
                            if (e instanceof C0922b7) {
                                throw ((C0922b7) e);
                            }
                            if (e instanceof C0919b4) {
                                throw ((C0919b4) e);
                            }
                        }
                        r12++;
                        c0921b7 = c0921b6;
                    }
                } catch (C0H e2) {
                    e = e2;
                    c0921b6 = c0921b7;
                }
            }
            c0921b6 = c0921b7;
            int r9 = c0921b6.A03();
            c0921b6.A06();
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            anonymousClass09.A00().A4R(file, this.A04);
            this.A06.put(str3, file);
            this.A04.AEH(str3, 2112, null, Long.valueOf(r9), Long.valueOf(jCurrentTimeMillis3), anonymousClass06);
            return file;
        } catch (C0919b4 e3) {
            this.A04.AEH(strAEH2, 2113, e3.toString(), null, null, anonymousClass08);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e3);
            return null;
        } catch (C0922b7 e4) {
            this.A04.AEH(strAEH, 2119, e4.toString(), null, null, anonymousClass07);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e4);
            return null;
        }
    }

    public static String A03(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            int r8 = bArrCopyOfRange[r7] - r6;
            String[] strArr = A0A;
            if (strArr[5].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "m9U6X0moZlc";
            strArr2[7] = "IfCNkNm6kG";
            bArrCopyOfRange[r7] = (byte) (r8 - 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-105, -33, -40, -22, -105, -39, -36, -36, -27, -105, -32, -27, -21, -36, -23, -23, -20, -25, -21, -36, -37, -91, -63, -75, -5, -2, 1, -6, -75, -8, 1, -6, -10, 3, -6, -7, -49, -75, -125, 117, -106, -55, -55, -70, -62, -59, -55, -113, 117, -7, 23, 25, 30, 31, 36, 29, -42, 28, 31, 34, 27, -42, 25, 37, 35, 38, 34, 27, 42, 27, -42, 4, 34, 36, 41, 42, 47, 40, -31, 39, 42, 45, 38, -31, 47, 48, 53, -31, 36, 48, 46, 49, 45, 38, 53, 38, -31, -91, -61, -59, -54, -53, -48, -55, -126, -47, -56, -126, -32, -2, 11, -60, 17, -67, 0, 9, 12, 16, 2, -67, 0, -2, 0, 5, 2, -67, 3, 6, 9, 2, -53, -80, -50, -37, -108, -31, -115, -33, -46, -50, -47, -115, -50, -32, -32, -46, -31, -32, -101, -69, -39, -26, -97, -20, -104, -22, -35, -39, -36, -104, -28, -35, -26, -33, -20, -32, -104, -25, -34, -104, -72, -39, -32, -39, -24, -35, -30, -37, -108, -41, -43, -41, -36, -39, -108, -38, -35, -32, -39, -108, -43, -38, -24, -39, -26, -108, -39, -20, -41, -39, -39, -40, -35, -30, -37, -108, -26, -39, -24, -26, -19, -108, -43, -24, -24, -39, -31, -28, -24, -25, -82, -108, -43, 2, 2, -1, 2, -80, -13, -15, -13, -8, -7, -2, -9, -80, 4, -8, -11, -80, -10, -7, -4, -11, -54, -9, -9, -12, -9, -91, -24, -15, -22, -26, -13, -18, -13, -20, -91, -21, -18, -15, -22, -72, -27, -27, -30, -27, -109, -42, -33, -30, -26, -36, -31, -38, -109, -26, -30, -24, -27, -42, -40, -72, -35, -46, -34, -36, -33, -37, -44, -29, -44, -113, -31, -44, -30, -33, -34, -35, -30, -44, -99, -65, -35, -28, -44, -39, -46, -117, -33, -38, -117, -35, -48, -52, -49, -117, -73, -70, -60, -51, -125, -68, -65, -62, -69, -125, -71, -73, -71, -66, -69, -18, 0, 0, -14, 1, -57, -68, -68, -68, 5, 8, 11, 4, -39, -50, -50, -50, 0, 13, 3, 17, 14, 8, 3, -2, 0, 18, 18, 4, 19, -50};
        String[] strArr = A0A;
        if (strArr[1].charAt(5) == strArr[3].charAt(5)) {
            throw new RuntimeException();
        }
        A0A[6] = "1YrvosXM8zHw8wsMUb3ulJ8Xgx5scBHO";
    }

    static {
        A04();
        A0B = C0925bA.class.getSimpleName();
    }

    public C0925bA(C7S c7s, AnonymousClass08 anonymousClass08, C0L c0l) {
        this.A05 = c7s;
        this.A08 = anonymousClass08.A02();
        this.A00 = anonymousClass08.A00();
        this.A04 = c0l;
        this.A01 = anonymousClass08.A01();
        this.A02 = anonymousClass08;
    }

    public static C0923b8 A00(Context context, String str) throws C0H {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int r1 = inputStreamOpen.read(bArr, 0, bArr.length);
                if (r1 != -1) {
                    byteArrayOutputStream.write(bArr, 0, r1);
                } else {
                    return new C0923b8(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (IOException e) {
            throw new C0H(A03(131, 18, 33), e);
        }
    }

    public static File A01(Context context) {
        return new File(context.getCacheDir(), A03(318, 15, 10));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ba A[Catch: all -> 0x0121, 0H -> 0x0123, TRY_ENTER, TryCatch #15 {0H -> 0x0123, blocks: (B:12:0x007c, B:36:0x0106, B:42:0x0119, B:34:0x0100, B:26:0x00ba, B:28:0x00c2), top: B:98:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2 A[Catch: all -> 0x0121, 0H -> 0x0123, TryCatch #15 {0H -> 0x0123, blocks: (B:12:0x007c, B:36:0x0106, B:42:0x0119, B:34:0x0100, B:26:0x00ba, B:28:0x00c2), top: B:98:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f2 A[Catch: all -> 0x0163, 0H -> 0x0165, TRY_ENTER, TryCatch #14 {0H -> 0x0165, blocks: (B:9:0x0051, B:15:0x0089, B:40:0x0113, B:47:0x0125, B:37:0x010a, B:39:0x0110, B:31:0x00f2, B:32:0x00f9), top: B:100:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0100 A[Catch: all -> 0x0121, 0H -> 0x0123, LOOP:0: B:32:0x00f9->B:34:0x0100, LOOP_END, TRY_ENTER, TryCatch #15 {0H -> 0x0123, blocks: (B:12:0x007c, B:36:0x0106, B:42:0x0119, B:34:0x0100, B:26:0x00ba, B:28:0x00c2), top: B:98:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0106 A[ADDED_TO_REGION, Catch: all -> 0x0121, 0H -> 0x0123, REMOVE, TRY_LEAVE, TryCatch #15 {0H -> 0x0123, blocks: (B:12:0x007c, B:36:0x0106, B:42:0x0119, B:34:0x0100, B:26:0x00ba, B:28:0x00c2), top: B:98:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x010a A[Catch: all -> 0x0163, 0H -> 0x0165, TRY_ENTER, TryCatch #14 {0H -> 0x0165, blocks: (B:9:0x0051, B:15:0x0089, B:40:0x0113, B:47:0x0125, B:37:0x010a, B:39:0x0110, B:31:0x00f2, B:32:0x00f9), top: B:100:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0119 A[Catch: all -> 0x0121, 0H -> 0x0123, TRY_ENTER, TRY_LEAVE, TryCatch #15 {0H -> 0x0123, blocks: (B:12:0x007c, B:36:0x0106, B:42:0x0119, B:34:0x0100, B:26:0x00ba, B:28:0x00c2), top: B:98:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:96:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void A05(Context context, C0921b6 c0921b6, String str, int r27, int r28, long j) throws Throwable {
        C0K c0920b5;
        int r21;
        int r9;
        int length;
        boolean z;
        boolean zA07;
        byte[] bArr;
        int r4;
        int r22;
        String strA03 = A03(263, 20, 39);
        String strA04 = A03(342, 22, 83);
        if (str.startsWith(strA04)) {
            String localUrl = str.substring(strA04.length());
            c0920b5 = A00(context, localUrl);
        } else {
            String strA05 = A03(333, 9, 65);
            if (str.startsWith(strA05)) {
                String localUrl2 = str.substring(strA05.length());
                c0920b5 = A00(context, localUrl2);
            } else {
                c0920b5 = new C0920b5(str, r27);
            }
        }
        try {
            if (this.A08) {
                try {
                    try {
                        String str2 = A03(303, 15, 31) + str + A03(38, 11, 9) + r28;
                        r9 = c0921b6.A03();
                        length = c0920b5.length();
                        if (A0A[2].length() != 16) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A0A;
                        strArr[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
                        strArr[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
                        if (length < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            zA07 = A07(c0921b6);
                            if (this.A08) {
                                String str3 = A03(149, 21, 44) + str + A03(22, 16, 73) + zA07;
                            }
                        }
                        try {
                            try {
                                if (!z || r9 < length) {
                                    c0920b5.ADc(r9);
                                    bArr = new byte[8192];
                                    while (true) {
                                        r4 = c0920b5.read(bArr);
                                        if (r4 == -1) {
                                            break;
                                        } else {
                                            c0921b6.A08(bArr, r4);
                                        }
                                    }
                                    if (!z || c0921b6.A03() == length) {
                                        c0921b6.A07();
                                        r22 = 0;
                                        if (c0920b5 instanceof C0920b5) {
                                            r22 = ((C0920b5) c0920b5).A06();
                                        }
                                        this.A05.A07().A9X(j, System.currentTimeMillis() - j, c0921b6.A03(), 0L, r22, null);
                                        c0920b5.close();
                                        return;
                                    }
                                    throw new C0922b7(A03(283, 20, 35));
                                }
                                c0920b5.close();
                                return;
                            } catch (C0H | IllegalArgumentException e) {
                                if (this.A08) {
                                    Log.e(A0B, strA03, e);
                                    return;
                                }
                                return;
                            }
                            if (!z) {
                                c0921b6.A07();
                            } else {
                                throw new C0922b7(A03(283, 20, 35));
                            }
                            r22 = 0;
                            if (c0920b5 instanceof C0920b5) {
                                r22 = ((C0920b5) c0920b5).A06();
                            }
                            this.A05.A07().A9X(j, System.currentTimeMillis() - j, c0921b6.A03(), 0L, r22, null);
                        } catch (C0H e2) {
                            e = e2;
                        }
                    } catch (C0H e3) {
                        e = e3;
                    }
                } catch (C0H e4) {
                    e = e4;
                }
                r21 = 0;
                if (c0920b5 instanceof C0920b5) {
                    r21 = ((C0920b5) c0920b5).A06();
                }
                try {
                    this.A05.A07().A9X(j, System.currentTimeMillis() - j, 0L, 0L, r21, null);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                }
            } else {
                r9 = c0921b6.A03();
                length = c0920b5.length();
                if (A0A[2].length() != 16) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0A;
                strArr2[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
                strArr2[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
                if (length < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    zA07 = A07(c0921b6);
                    if (this.A08) {
                        String str4 = A03(149, 21, 44) + str + A03(22, 16, 73) + zA07;
                    }
                }
                if (!z) {
                    c0920b5.ADc(r9);
                    bArr = new byte[8192];
                    while (true) {
                        r4 = c0920b5.read(bArr);
                        if (r4 == -1) {
                            break;
                        } else {
                            c0921b6.A08(bArr, r4);
                        }
                    }
                    if (!z) {
                        c0921b6.A07();
                    } else {
                        throw new C0922b7(A03(283, 20, 35));
                    }
                    r22 = 0;
                    if (c0920b5 instanceof C0920b5) {
                        r22 = ((C0920b5) c0920b5).A06();
                    }
                    this.A05.A07().A9X(j, System.currentTimeMillis() - j, c0921b6.A03(), 0L, r22, null);
                    c0920b5.close();
                    return;
                }
                c0920b5.ADc(r9);
                bArr = new byte[8192];
                while (true) {
                    r4 = c0920b5.read(bArr);
                    if (r4 == -1) {
                        break;
                    } else {
                        c0921b6.A08(bArr, r4);
                    }
                }
                if (!z) {
                    c0921b6.A07();
                } else {
                    throw new C0922b7(A03(283, 20, 35));
                }
                r22 = 0;
                if (c0920b5 instanceof C0920b5) {
                    r22 = ((C0920b5) c0920b5).A06();
                }
                this.A05.A07().A9X(j, System.currentTimeMillis() - j, c0921b6.A03(), 0L, r22, null);
                c0920b5.close();
                return;
                if (!z) {
                    c0921b6.A07();
                } else {
                    throw new C0922b7(A03(283, 20, 35));
                }
                r22 = 0;
                if (c0920b5 instanceof C0920b5) {
                    r22 = ((C0920b5) c0920b5).A06();
                }
                this.A05.A07().A9X(j, System.currentTimeMillis() - j, c0921b6.A03(), 0L, r22, null);
                c0920b5.close();
                return;
                r21 = 0;
                if (c0920b5 instanceof C0920b5) {
                    r21 = ((C0920b5) c0920b5).A06();
                }
                this.A05.A07().A9X(j, System.currentTimeMillis() - j, 0L, 0L, r21, null);
                throw e;
            }
        } catch (C0H e5) {
            e = e5;
        }
        try {
            c0920b5.close();
        } catch (C0H | IllegalArgumentException e6) {
            boolean z2 = this.A08;
            String[] strArr3 = A0A;
            if (strArr3[5].length() != strArr3[7].length()) {
                A0A[6] = "T9HhHUPHmRtDRYih6csTBmWckuigXZik";
                if (z2) {
                    Log.e(A0B, strA03, e6);
                }
            } else if (z2) {
                Log.e(A0B, strA03, e6);
            }
        }
        throw th;
    }

    private void A06(C0921b6 c0921b6) {
        try {
            File fileA04 = c0921b6.A04();
            if (fileA04.exists()) {
                c0921b6.A06();
                boolean zDelete = fileA04.delete();
                if (this.A08) {
                    Log.i(A0B, A03(170, 52, 40) + zDelete);
                }
            }
        } catch (Exception e) {
            if (this.A08) {
                Log.e(A0B, A03(108, 23, 81), e);
            }
        }
    }

    private boolean A07(C0921b6 c0921b6) {
        try {
            c0921b6.A05();
            return true;
        } catch (C0919b4 e) {
            boolean z = this.A08;
            if (A0A[6].charAt(7) == 'U') {
                throw new RuntimeException();
            }
            A0A[6] = "AEs2mSbxTVyMZvMH4XlDgcN9VznTkYzp";
            if (z) {
                Log.e(A0B, A03(244, 19, 57), e);
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> AnonymousClass02<T> A08(AnonymousClass06 anonymousClass06, AnonymousClass09<T> anonymousClass09) {
        Semaphore semaphore;
        if (anonymousClass09.A03()) {
            File file = this.A06.get(anonymousClass06.A09);
            if (file != null) {
                this.A04.AEI(anonymousClass06.A09, true, anonymousClass06);
                return anonymousClass09.A00().A3I(file, this.A04);
            }
            this.A04.AEI(anonymousClass06.A09, false, anonymousClass06);
            return new AnonymousClass02<>(false, null);
        }
        String str = anonymousClass06.A09;
        String str2 = anonymousClass06.A04;
        StringBuilder sb = new StringBuilder();
        String baseUrl = this.A03.A03(str);
        String extension = sb.append(baseUrl).append(str2).toString();
        synchronized (this.A07) {
            semaphore = this.A07.get(extension);
            if (semaphore == null) {
                semaphore = new Semaphore(1);
                this.A07.put(extension, semaphore);
            }
            try {
            } catch (Throwable th) {
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                    throw th;
                }
            }
        }
        try {
            semaphore.acquire();
            File fileA02 = A02(anonymousClass06, str, extension, this.A01, anonymousClass09);
            if (fileA02 != null) {
                AnonymousClass02<T> anonymousClass02A3I = anonymousClass09.A00().A3I(fileA02, this.A04);
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                }
                return anonymousClass02A3I;
            }
            AnonymousClass02<T> anonymousClass02 = new AnonymousClass02<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
            }
            return anonymousClass02;
        } catch (InterruptedException unused) {
            if (this.A08) {
                StringBuilder sb2 = new StringBuilder();
                String baseUrl2 = A03(97, 11, 22);
                StringBuilder sbAppend = sb2.append(baseUrl2).append(str);
                String baseUrl3 = A03(0, 22, 43);
                sbAppend.append(baseUrl3).toString();
            }
            AnonymousClass02<T> anonymousClass03 = new AnonymousClass02<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
                return anonymousClass03;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final AnonymousClass02<Bitmap> AEh(AnonymousClass06 anonymousClass06, boolean z) {
        return A08(anonymousClass06, new AnonymousClass09(new C0928bD(anonymousClass06.A01, anonymousClass06.A00, this.A02.A04(), this.A02.A03(), z)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final File AEi(AnonymousClass06 anonymousClass06) {
        AnonymousClass09 anonymousClass09 = new AnonymousClass09(new C0927bC());
        anonymousClass09.A01(true);
        anonymousClass09.A02(false);
        return (File) A08(anonymousClass06, anonymousClass09).A00();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final String AEj(AnonymousClass06 anonymousClass06) {
        return (String) A08(anonymousClass06, new AnonymousClass09(new C0926bB())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final String AEk(AnonymousClass06 anonymousClass06) {
        AnonymousClass09 anonymousClass09 = new AnonymousClass09(new C0926bB());
        anonymousClass09.A01(true);
        anonymousClass09.A02(false);
        return (String) A08(anonymousClass06, anonymousClass09).A00();
    }
}

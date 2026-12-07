package com.facebook.ads.redexgen.X;

import android.util.Pair;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HM {
    public static byte[] A00;
    public static String[] A01 = {"hLuAeVo", "xAd", "BycTw1zmUt42SK9Tl7PmiYbTXOv2h", "PsetfG6yciY5a2BvCaZ", "D9JCYa2SYwqlcDmoI8QxkPMLQh1jrwYx", "z42CWN0IsG1EBL", "CLFdSzfEbp5p3IaxEHP", "w1O1Tcjq0FMnxE"};
    public static final byte[] A02;
    public static final int[] A03;
    public static final int[] A04;

    public static String A04(int r3, int r4, int r5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r3, r3 + r4);
        for (int r6 = 0; r6 < bArrCopyOfRange.length; r6++) {
            bArrCopyOfRange[r6] = (byte) ((bArrCopyOfRange[r6] - r5) - 120);
            String[] strArr = A01;
            if (strArr[6].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "Dt6";
            strArr2[2] = "OnDLvfdZPAa4wnGN2lHsysDkDPPP1";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{56, 81, 86, 88, 83, 83, 82, 85, 87, 72, 71, 3, 68, 88, 71, 76, 82, 3, 82, 69, 77, 72, 70, 87, 3, 87, 92, 83, 72, 29, 3, 53, 78, 83, 85, 80, 80, 79, 82, 84, 69, 68, 0, 69, 80, 35, 79, 78, 70, 73, 71, 26, 0};
        String[] strArr = A01;
        if (strArr[0].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "c3c";
        strArr2[2] = "iYeoIjHtwrae0f23gr6EBkw9G0Kfv";
    }

    static {
        A05();
        A02 = new byte[]{0, 0, 0, 1};
        A04 = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
        A03 = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int A00(C0393Hg c0393Hg) {
        int r1 = c0393Hg.A04(5);
        if (r1 == 31) {
            int audioObjectType = c0393Hg.A04(6);
            return audioObjectType + 32;
        }
        return r1;
    }

    public static int A01(C0393Hg c0393Hg) {
        int r1 = c0393Hg.A04(4);
        if (r1 == 15) {
            int frequencyIndex = c0393Hg.A04(24);
            return frequencyIndex;
        }
        HI.A03(r1 < 13);
        int frequencyIndex2 = A04[r1];
        return frequencyIndex2;
    }

    public static Pair<Integer, Integer> A02(C0393Hg c0393Hg, boolean z) throws C02129d {
        int r6 = A00(c0393Hg);
        int r5 = A01(c0393Hg);
        int channelConfiguration = c0393Hg.A04(4);
        if (r6 == 5 || r6 == 29) {
            r5 = A01(c0393Hg);
            String[] strArr = A01;
            String str = strArr[0];
            String str2 = strArr[4];
            int sampleRate = str.length();
            int audioObjectType = str2.length();
            if (sampleRate == audioObjectType) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[7] = "JGW5XGvoVK0qP1";
            strArr2[5] = "AxLOy3pO6f4GWD";
            r6 = A00(c0393Hg);
            if (r6 == 22) {
                channelConfiguration = c0393Hg.A04(4);
            }
        }
        if (z) {
            switch (r6) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    A06(c0393Hg, r6, channelConfiguration);
                    switch (r6) {
                        case 17:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                            int epConfig = c0393Hg.A04(2);
                            if (epConfig == 2 || epConfig == 3) {
                                throw new C02129d(A04(31, 22, 104) + epConfig);
                            }
                            break;
                    }
                    break;
                case 5:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 18:
                default:
                    throw new C02129d(A04(0, 31, 107) + r6);
            }
        }
        int channelCount = A03[channelConfiguration];
        HI.A03(channelCount != -1);
        return Pair.create(Integer.valueOf(r5), Integer.valueOf(channelCount));
    }

    public static Pair<Integer, Integer> A03(byte[] bArr) throws C02129d {
        return A02(new C0393Hg(bArr), false);
    }

    public static void A06(C0393Hg c0393Hg, int r8, int r9) {
        c0393Hg.A08(1);
        if (c0393Hg.A0F()) {
            c0393Hg.A08(14);
        }
        boolean zA0F = c0393Hg.A0F();
        String[] strArr = A01;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "nlb";
        strArr2[2] = "S8LKkeIYdF4OoMAzerSloF9wgi0dm";
        if (r9 != 0) {
            if (r8 == 6 || r8 == 20) {
                c0393Hg.A08(3);
            }
            if (zA0F) {
                if (r8 == 22) {
                    String[] strArr3 = A01;
                    if (strArr3[0].length() != strArr3[4].length()) {
                        String[] strArr4 = A01;
                        strArr4[6] = "BiS0DBnBbJBeAmhr68B";
                        strArr4[3] = "FFiJeWYvMIC9W9Y4RTY";
                        c0393Hg.A08(16);
                    } else {
                        String[] strArr5 = A01;
                        strArr5[7] = "qOSfS5LOAo7Xl2";
                        strArr5[5] = "vocqRDobCtB3dP";
                        c0393Hg.A08(16);
                    }
                }
                if (r8 == 17 || r8 == 19 || r8 == 20 || r8 == 23) {
                    c0393Hg.A08(3);
                }
                c0393Hg.A08(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static byte[] A07(int r3, int r4, int r5) {
        return new byte[]{(byte) (((r3 << 3) & 248) | ((r4 >> 1) & 7)), (byte) (((r4 << 7) & 128) | ((r5 << 3) & 120))};
    }

    public static byte[] A08(byte[] bArr, int r5, int r6) {
        byte[] bArr2 = A02;
        byte[] bArr3 = new byte[bArr2.length + r6];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, r5, bArr3, bArr2.length, r6);
        return bArr3;
    }
}

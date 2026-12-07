package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class I5 {
    public static byte[] A02;
    public static String[] A03 = {"ByJYsTLYuoR6uc8r", "JtyXwt9Aly6TcqGHtKIVJmBsk4OeLfoM", "a9HBAd1W81XiearAjjAT3V1ZsLEmO9Oi", "EXNlrjnsmLCbvnLTR5jNuRmyx9d0ZBX8", "CaQoJFxeqSTbWtIeh0kRdnuLPh9NlfCW", "NDFH7JBJhJBLaqfKHqozYt4fbxKVNhf7", "NTYlS1n6YEIgBX9wiCzSTuRNkv1W0ADe", "oBB1NAAyCwUYb6ONAQdFrjyju4xXh"};
    public final int A00;
    public final List<byte[]> A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{83, 100, 100, 121, 100, 54, 102, 119, 100, 101, 127, 120, 113, 54, 94, 83, 64, 85, 54, 117, 121, 120, 112, 127, 113};
    }

    static {
        A02();
    }

    public I5(List<byte[]> initializationData, int r2) {
        this.A01 = initializationData;
        this.A00 = r2;
    }

    public static I5 A00(C0394Hh c0394Hh) throws C02129d {
        try {
            c0394Hh.A0Z(21);
            int r12 = c0394Hh.A0E() & 3;
            int r10 = c0394Hh.A0E();
            int r9 = 0;
            int r5 = c0394Hh.A06();
            for (int i = 0; i < r10; i++) {
                c0394Hh.A0Z(1);
                int csdStartPosition = c0394Hh.A0I();
                for (int csdLength = 0; csdLength < csdStartPosition; csdLength++) {
                    int numberOfArrays = c0394Hh.A0I();
                    int lengthSizeMinusOne = numberOfArrays + 4;
                    r9 += lengthSizeMinusOne;
                    c0394Hh.A0Z(numberOfArrays);
                }
            }
            c0394Hh.A0Y(r5);
            byte[] bArr = new byte[r9];
            int bufferPosition = 0;
            String[] strArr = A03;
            String str = strArr[2];
            String str2 = strArr[4];
            int numberOfArrays2 = str.charAt(26);
            int lengthSizeMinusOne2 = str2.charAt(26);
            if (numberOfArrays2 != lengthSizeMinusOne2) {
                A03[7] = "2";
                for (int r6 = 0; r6 < r10; r6++) {
                    c0394Hh.A0Z(1);
                    int r4 = c0394Hh.A0I();
                    for (int csdStartPosition2 = 0; csdStartPosition2 < r4; csdStartPosition2++) {
                        int csdLength2 = c0394Hh.A0I();
                        byte[] bArr2 = C0390Hd.A03;
                        int numberOfArrays3 = C0390Hd.A03.length;
                        System.arraycopy(bArr2, 0, bArr, bufferPosition, numberOfArrays3);
                        int lengthSizeMinusOne3 = C0390Hd.A03.length;
                        int bufferPosition2 = bufferPosition + lengthSizeMinusOne3;
                        byte[] bArr3 = c0394Hh.A00;
                        int lengthSizeMinusOne4 = c0394Hh.A06();
                        System.arraycopy(bArr3, lengthSizeMinusOne4, bArr, bufferPosition2, csdLength2);
                        bufferPosition = bufferPosition2 + csdLength2;
                        c0394Hh.A0Z(csdLength2);
                    }
                }
                int numberOfArrays4 = r12 + 1;
                return new I5(r9 == 0 ? null : Collections.singletonList(bArr), numberOfArrays4);
            }
            throw new RuntimeException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C02129d(A01(0, 25, 65), e);
        }
    }
}

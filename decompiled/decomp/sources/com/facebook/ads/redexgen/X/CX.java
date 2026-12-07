package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CX {
    public static String[] A04 = {"1Xip6MK3UX39SbdrhQxDlLsVDK2jyOlR", "AU2BHKQnn2fYqPG5g1tvrnNHtccLtsvW", "5fujN1flEc5Me9dyDOpwJW6OKLh1geLG", "d2hyRAFooTRyki1bdAaACMGjhokH1kbm", "1id0n4LmWumjAHQEVAwGAQFe8ZjykTcE", "nyz5FVBYTM1P8JU78hecVl8rttPnaVCa", "YJ", "Rq"};
    public int A00;
    public int A01;
    public final int A02;
    public final byte[] A03;

    public CX(byte[] bArr) {
        this.A03 = bArr;
        this.A02 = bArr.length;
    }

    private void A00() {
        int r0;
        int r1 = this.A01;
        HI.A04(r1 >= 0 && (r1 < (r0 = this.A02) || (r1 == r0 && this.A00 == 0)));
    }

    public final int A01() {
        return (this.A01 * 8) + this.A00;
    }

    public final int A02(int r7) {
        int bitsRead = this.A01;
        int tempByteOffset = Math.min(r7, 8 - this.A00);
        int r4 = bitsRead + 1;
        int tempByteOffset2 = this.A03[bitsRead];
        int tempByteOffset3 = ((tempByteOffset2 & 255) >> this.A00) & (255 >> (8 - tempByteOffset));
        while (tempByteOffset < r7) {
            int returnValue = this.A03[r4];
            tempByteOffset3 |= (returnValue & 255) << tempByteOffset;
            tempByteOffset += 8;
            r4++;
        }
        int returnValue2 = (-1) >>> (32 - r7);
        int tempByteOffset4 = tempByteOffset3 & returnValue2;
        A03(r7);
        return tempByteOffset4;
    }

    public final void A03(int r4) {
        int numBytes = r4 / 8;
        int r2 = this.A01 + numBytes;
        this.A01 = r2;
        int r1 = this.A00 + (r4 - (numBytes * 8));
        this.A00 = r1;
        if (r1 > 7) {
            this.A01 = r2 + 1;
            this.A00 = r1 - 8;
        }
        A00();
        String[] strArr = A04;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A04[2] = "0KTU32mldvOu3DR9Ufqh7FWixRDNtvi7";
    }

    public final boolean A04() {
        boolean returnValue = (((this.A03[this.A01] & 255) >> this.A00) & 1) == 1;
        A03(1);
        return returnValue;
    }
}

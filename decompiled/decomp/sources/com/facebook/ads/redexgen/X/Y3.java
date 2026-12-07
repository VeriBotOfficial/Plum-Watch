package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y3 implements C7j {
    public static byte[] A04;
    public static String[] A05 = {"D3PJ2GNcgNGI4MtKfCaHjqEOfdHoPcVQ", "EJL0aGmI3i0Imoz4UWgpTxwTxGm9WRxT", "tfWCUNw0WGkvc5ldnWfg2BDK3aY0ceq2", "VYnzwe", "FWw4Dif8pFGferaZg4Cc6MDYh6zRU5", "BYQArfMrHiqwTG3fAjpcYjBOCFZN2nO4", "ZJiZak5asVL", "k4pPkd4ODWsyAa7ylPFb6IMORyuDH4"};
    public Context A00;
    public final C7i A02;
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public C01687g A01 = A00();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{107, 127, 96, 112, 124, 106, 123, 123, 102, 97, 104, 124, 112, 100, 106, 118};
    }

    static {
        A03();
    }

    public Y3(Context context, C7i c7i) {
        this.A00 = context;
        this.A02 = c7i;
    }

    private C01687g A00() {
        return C01687g.A00(C0453Jt.A00(this.A00).getString(A01(0, 16, 81), null));
    }

    private void A02() {
        this.A02.AA6(new Y4(this));
    }

    public final void A04(String[] strArr, Integer num, Integer num2) {
        C01687g c01687g = new C01687g(strArr, num, num2);
        C01687g newSettings = this.A01;
        if (c01687g.equals(newSettings)) {
            return;
        }
        this.A01 = c01687g;
        this.A03.set(true);
        SharedPreferences sharedPreferencesA00 = C0453Jt.A00(this.A00);
        if (A05[2].charAt(16) != 'n') {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[7] = "txsFPtaRD11LyA3dzoyK5U0Vbdrctz";
        strArr2[4] = "NLpqiEYsaOJ6LGl2A1qehjxsg53G43";
        SharedPreferences.Editor editorEdit = sharedPreferencesA00.edit();
        C01687g newSettings2 = this.A01;
        editorEdit.putString(A01(0, 16, 81), newSettings2.A07()).apply();
    }

    @Override // com.facebook.ads.redexgen.X.C7j
    public final C01687g A6c() {
        A02();
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.C7j
    public final boolean A92() {
        A02();
        if (this.A01 == null) {
            return false;
        }
        Set<String> setA0Z = IP.A0Z(this.A00);
        String identifier = this.A01.A07();
        Iterator<String> it = setA0Z.iterator();
        while (it.hasNext()) {
            if (identifier.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C7j
    public final boolean AFY() {
        A02();
        return this.A03.getAndSet(false);
    }
}

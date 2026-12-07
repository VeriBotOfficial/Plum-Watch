package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZH implements InterfaceC00843n {
    public final /* synthetic */ EH A00;
    public final /* synthetic */ C3i A01;

    public ZH(EH eh, C3i c3i) {
        this.A00 = eh;
        this.A01 = c3i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00843n
    public final Object A4T(int r2) {
        C00793g compatInfo = this.A01.A00(r2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00843n
    public final List<Object> A5c(String str, int r7) {
        List<C00793g> listA03 = this.A01.A03(str, r7);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int r1 = 0; r1 < infoCount; r1++) {
            arrayList.add(listA03.get(r1).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00843n
    public final Object A5d(int r2) {
        C00793g compatInfo = this.A01.A01(r2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00843n
    public final boolean ADn(int r2, int r3, Bundle bundle) {
        return this.A01.A04(r2, r3, bundle);
    }
}

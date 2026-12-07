package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0361Fx implements InterfaceC0945bb {
    public final /* synthetic */ C0944ba A00;

    public C0361Fx(C0944ba c0944ba) {
        this.A00 = c0944ba;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0945bb
    public final void ACr() {
        ArrayList arrayList;
        synchronized (this.A00.A06) {
            arrayList = new ArrayList(this.A00.A06.size());
            for (Runnable runnable : this.A00.A06.values()) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
            }
            this.A00.A06.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        if (this.A00.A01 == null) {
            return;
        }
        this.A00.A01.ACr();
    }
}

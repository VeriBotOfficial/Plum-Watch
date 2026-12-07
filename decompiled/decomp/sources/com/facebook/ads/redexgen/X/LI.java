package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;
import android.widget.EditText;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Li implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C0697Tp A01;

    public Li(C0697Tp c0697Tp, EditText editText) {
        this.A01 = c0697Tp;
        this.A00 = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int r4) {
        this.A01.A03.execute(new C0698Tq(this, dialogInterface));
    }
}

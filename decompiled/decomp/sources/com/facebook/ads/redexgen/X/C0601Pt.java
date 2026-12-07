package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0601Pt implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C01576s A00;

    public C0601Pt(C01576s c01576s) {
        this.A00 = c01576s;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int r3) {
        new Handler(Looper.getMainLooper()).post(new K1(this, r3));
    }
}

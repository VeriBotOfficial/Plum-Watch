package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0505Lx extends View {
    public int A00;
    public Paint A01;
    public Paint A02;
    public Paint A03;
    public boolean A04;

    public C0505Lx(YA ya) {
        this(ya, 60, true);
    }

    public C0505Lx(YA ya, int r5, boolean z) {
        super(ya);
        this.A00 = r5;
        this.A04 = z;
        if (z) {
            Paint paint = new Paint();
            this.A02 = paint;
            paint.setColor(-3355444);
            this.A02.setStyle(Paint.Style.STROKE);
            this.A02.setStrokeWidth(3.0f);
            this.A02.setAntiAlias(true);
            Paint paint2 = new Paint();
            this.A01 = paint2;
            paint2.setColor(-1287371708);
            this.A01.setStyle(Paint.Style.FILL);
            this.A01.setAntiAlias(true);
            Paint paint3 = new Paint();
            this.A03 = paint3;
            paint3.setColor(-1);
            this.A03.setStyle(Paint.Style.STROKE);
            this.A03.setStrokeWidth(6.0f);
            this.A03.setAntiAlias(true);
        }
    }

    public RelativeLayout.LayoutParams getDefaultLayoutParams() {
        float f = C0477Ku.A02;
        int r1 = this.A00;
        float density = r1;
        int r2 = (int) (density * f);
        float density2 = r1;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(r2, (int) (density2 * f));
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        return layoutParams;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.A04) {
            if (canvas.isHardwareAccelerated() && Build.VERSION.SDK_INT < 17) {
                setLayerType(1, null);
            }
            int r7 = Math.min(canvas.getWidth(), canvas.getHeight());
            int r6 = r7 / 2;
            int r5 = r7 / 2;
            int edgeLength = r6 * 2;
            int r4 = edgeLength / 3;
            canvas.drawCircle(r6, r5, r4, this.A02);
            int edgeLength2 = r4 - 2;
            canvas.drawCircle(r6, r5, edgeLength2, this.A01);
            int centerY = r7 / 3;
            int centerX = r7 / 3;
            int edgeLength3 = centerY * 2;
            float f = edgeLength3;
            int edgeLength4 = centerX * 2;
            canvas.drawLine(centerY, centerX, f, edgeLength4, this.A03);
            int edgeLength5 = centerY * 2;
            int edgeLength6 = centerX * 2;
            canvas.drawLine(edgeLength5, centerX, centerY, edgeLength6, this.A03);
        }
        super.onDraw(canvas);
    }
}

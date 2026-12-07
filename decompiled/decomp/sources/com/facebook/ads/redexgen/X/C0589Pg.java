package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0589Pg extends RelativeLayout {
    public static String[] A03 = {"Z7YDROQZDOzGgLZ6JRzm0VB6SZj4zDor", "PEDxZ1hmcJv2HtokqPZuboN03zqPqfuu", "ZN3aiXgGzfL", "UoQOzdqMFdmvRVk6jZTbQbhJ01APWmUd", "BWydKlRDXGFiivyHlYlBLR13h8bygoZy", "calSGpe10AH6YV6oPZJsWkhcYoOFDSm8", "CqyCvSup05V", "6oqVw1T1HmkJfSZKyFG8rr7XXeYSScI0"};
    public C01506j A00;
    public WeakReference<InterfaceC0588Pf> A01;
    public final QW A02;

    /* JADX WARN: Multi-variable type inference failed */
    public C0589Pg(YA ya, QW qw) {
        super(ya);
        this.A02 = qw;
        LV.A0J((View) qw);
        addView(qw.getView(), new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void A00(PX px) {
        addView(px, new RelativeLayout.LayoutParams(-1, -1));
        this.A00 = (C01506j) px;
    }

    public final void A01(PX px) {
        LV.A0J(px);
        this.A00 = null;
    }

    public final boolean A02() {
        return this.A02.A8S();
    }

    public int getCurrentPosition() {
        return this.A02.getCurrentPosition();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r6, int r7, int r8, int r9) {
        ((View) this.A02).layout(0, 0, getWidth(), getHeight());
        C01506j c01506j = this.A00;
        if (c01506j != null) {
            c01506j.layout(0, 0, getWidth(), getHeight());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int r12, int r13) {
        boolean z = false;
        int videoWidth = this.A02.getVideoWidth();
        int heightSpecSize = this.A02.getVideoHeight();
        int defaultSize = getDefaultSize(videoWidth, r12);
        int height = getDefaultSize(heightSpecSize, r13);
        if (videoWidth > 0 && heightSpecSize > 0) {
            z = true;
            int widthSpecMode = View.MeasureSpec.getMode(r12);
            String[] strArr = A03;
            String str = strArr[5];
            String str2 = strArr[4];
            int mVideoWidth = str.charAt(24);
            if (mVideoWidth == str2.charAt(24)) {
                throw new RuntimeException();
            }
            A03[1] = "CDDJeYuNvDEJubiWpvjZnzRFdpaPIWUA";
            int widthSpecSize = View.MeasureSpec.getSize(r12);
            int mVideoHeight = View.MeasureSpec.getMode(r13);
            int mVideoWidth2 = View.MeasureSpec.getSize(r13);
            if (widthSpecMode != 1073741824 || mVideoHeight != 1073741824) {
                if (widthSpecMode == 1073741824) {
                    defaultSize = widthSpecSize;
                    height = (defaultSize * heightSpecSize) / videoWidth;
                    if (mVideoHeight == Integer.MIN_VALUE && height > mVideoWidth2) {
                        height = mVideoWidth2;
                    }
                } else if (mVideoHeight == 1073741824) {
                    height = mVideoWidth2;
                    defaultSize = (height * videoWidth) / heightSpecSize;
                    String[] strArr2 = A03;
                    String str3 = strArr2[7];
                    String str4 = strArr2[0];
                    int mVideoHeight2 = str3.charAt(1);
                    int mVideoWidth3 = str4.charAt(1);
                    if (mVideoHeight2 != mVideoWidth3) {
                        String[] strArr3 = A03;
                        strArr3[7] = "6OY3VkVRTo9gTvB5T4EFQBtDC7FaIDf0";
                        strArr3[0] = "lXHmnICBdoyL7DjWTMRRGmshSxtLnfI6";
                        if (widthSpecMode == Integer.MIN_VALUE) {
                            if (defaultSize > widthSpecSize) {
                                defaultSize = widthSpecSize;
                            }
                        }
                    } else if (widthSpecMode == Integer.MIN_VALUE) {
                        if (defaultSize > widthSpecSize) {
                            defaultSize = widthSpecSize;
                        }
                    }
                } else {
                    defaultSize = videoWidth;
                    height = heightSpecSize;
                    if (mVideoHeight == Integer.MIN_VALUE && height > mVideoWidth2) {
                        height = mVideoWidth2;
                        defaultSize = (height * videoWidth) / heightSpecSize;
                    }
                    if (widthSpecMode == Integer.MIN_VALUE && defaultSize > widthSpecSize) {
                        defaultSize = widthSpecSize;
                        height = (defaultSize * heightSpecSize) / videoWidth;
                    }
                }
            } else {
                defaultSize = widthSpecSize;
                height = mVideoWidth2;
                int mVideoWidth4 = defaultSize * heightSpecSize;
                if (videoWidth * height < mVideoWidth4) {
                    defaultSize = (height * videoWidth) / heightSpecSize;
                } else {
                    int r6 = videoWidth * height;
                    int r5 = defaultSize * heightSpecSize;
                    if (A03[3].charAt(9) != 104) {
                        A03[3] = "fC7LLJ1Dm89Wzyv9Y7CU7RKyEHK0kUw2";
                        if (r6 > r5) {
                            height = (defaultSize * heightSpecSize) / videoWidth;
                        }
                    } else if (r6 > r5) {
                        height = (defaultSize * heightSpecSize) / videoWidth;
                    }
                }
            }
        }
        setMeasuredDimension(defaultSize, height);
        int mVideoWidth5 = A03[3].charAt(9);
        if (mVideoWidth5 != 104) {
            A03[1] = "jUvlMuc6V7f2FSIr4bukaecFyxTPY1HC";
            if (!z) {
                return;
            }
        } else if (!z) {
            return;
        }
        WeakReference<InterfaceC0588Pf> weakReference = this.A01;
        if (weakReference != null && weakReference.get() != null) {
            this.A01.get().ADP();
        }
    }

    public void setViewImplInflationListener(InterfaceC0588Pf interfaceC0588Pf) {
        this.A01 = new WeakReference<>(interfaceC0588Pf);
    }
}

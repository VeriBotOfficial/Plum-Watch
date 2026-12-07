package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C0293Da;
import com.facebook.ads.redexgen.X.C0394Hh;
import com.facebook.ads.redexgen.X.Dc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static String[] A01 = {"Fj6tNBtCDQorDDRB8rlCvgh5U", "WjsrXIvjaXWJfVS9HJUoXReCigN3AWnH", "EnjdgAbhPgmDFJfoxAQx5MWPhLMNNNIQ", "m4AtDB", "J2M0MPXR2FsyD2LPqM1vNy6AoDt0wrI3", "lfCbsFO83L7ZnWbz1OnU0Rcd2vRxCyg4", "h3dCOXap4xB1CremU2yC3olUNZ9qCbAx", "fKjKK3msf6IhHOCX9UCClQcPumZ86rhc"};
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C0293Da();
    public final List<Dc> A00;

    public SpliceScheduleCommand(Parcel parcel) {
        int r3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(r3);
        for (int r1 = 0; r1 < r3; r1++) {
            arrayList.add(Dc.A00(parcel));
        }
        this.A00 = Collections.unmodifiableList(arrayList);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C0293Da c0293Da) {
        this(parcel);
    }

    public SpliceScheduleCommand(List<Dc> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    public static SpliceScheduleCommand A00(C0394Hh c0394Hh) {
        int r6 = c0394Hh.A0E();
        ArrayList arrayList = new ArrayList(r6);
        for (int r4 = 0; r4 < r6; r4++) {
            Dc dcA02 = Dc.A02(c0394Hh);
            if (A01[7].charAt(26) != 'Z') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "3NZ1BzqsnCFq7n6LzneX7k935";
            strArr[3] = "BEQGGH";
            arrayList.add(dcA02);
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int r5) {
        int size = this.A00.size();
        parcel.writeInt(size);
        for (int i = 0; i < size; i++) {
            this.A00.get(i).A04(parcel);
        }
    }
}

package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/primaryfilter/VegModePopupInfo;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "subtitle", "e", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "b", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "", "Lin/swiggy/android/tejas/feature/home/model/primaryfilter/Options;", "options", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/home/model/primaryfilter/VegModeUserPrefOption;", "vegModeUserPrefOption", "Lin/swiggy/android/tejas/feature/home/model/primaryfilter/VegModeUserPrefOption;", "h", "()Lin/swiggy/android/tejas/feature/home/model/primaryfilter/VegModeUserPrefOption;", "Lin/swiggy/android/tejas/feature/home/model/VegModeSelectType;", "vegModeSelectType", "Lin/swiggy/android/tejas/feature/home/model/VegModeSelectType;", "g", "()Lin/swiggy/android/tejas/feature/home/model/VegModeSelectType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class VegModePopupInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VegModePopupInfo> CREATOR = new a();
    private final CTA cta;

    @NotNull
    private final String image;

    @NotNull
    private final List<Options> options;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    @NotNull
    private final VegModeSelectType vegModeSelectType;

    @NotNull
    private final VegModeUserPrefOption vegModeUserPrefOption;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            CTA ctaCreateFromParcel = parcel.readInt() == 0 ? null : CTA.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = com.swiggy.gandalf.widgets.v2.h.a(Options.CREATOR, parcel, arrayList, iA, 1);
            }
            return new VegModePopupInfo(string, string2, string3, ctaCreateFromParcel, arrayList, VegModeUserPrefOption.CREATOR.createFromParcel(parcel), VegModeSelectType.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new VegModePopupInfo[i2];
        }
    }

    public VegModePopupInfo(String str, String str2, String str3, CTA cta, ArrayList arrayList, VegModeUserPrefOption vegModeUserPrefOption, VegModeSelectType vegModeSelectType) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        vegModeUserPrefOption.getClass();
        vegModeSelectType.getClass();
        this.title = str;
        this.subtitle = str2;
        this.image = str3;
        this.cta = cta;
        this.options = arrayList;
        this.vegModeUserPrefOption = vegModeUserPrefOption;
        this.vegModeSelectType = vegModeSelectType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getOptions() {
        return this.options;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VegModePopupInfo)) {
            return false;
        }
        VegModePopupInfo vegModePopupInfo = (VegModePopupInfo) obj;
        return Intrinsics.e(this.title, vegModePopupInfo.title) && Intrinsics.e(this.subtitle, vegModePopupInfo.subtitle) && Intrinsics.e(this.image, vegModePopupInfo.image) && Intrinsics.e(this.cta, vegModePopupInfo.cta) && Intrinsics.e(this.options, vegModePopupInfo.options) && Intrinsics.e(this.vegModeUserPrefOption, vegModePopupInfo.vegModeUserPrefOption) && this.vegModeSelectType == vegModePopupInfo.vegModeSelectType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final VegModeSelectType getVegModeSelectType() {
        return this.vegModeSelectType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final VegModeUserPrefOption getVegModeUserPrefOption() {
        return this.vegModeUserPrefOption;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.image);
        CTA cta = this.cta;
        return this.vegModeSelectType.hashCode() + ((this.vegModeUserPrefOption.hashCode() + l.d((iB + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.options)) * 31);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.image;
        CTA cta = this.cta;
        List<Options> list = this.options;
        VegModeUserPrefOption vegModeUserPrefOption = this.vegModeUserPrefOption;
        VegModeSelectType vegModeSelectType = this.vegModeSelectType;
        StringBuilder sbW = w.w("VegModePopupInfo(title=", str, ", subtitle=", str2, ", image=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", options=");
        sbW.append(list);
        sbW.append(", vegModeUserPrefOption=");
        sbW.append(vegModeUserPrefOption);
        sbW.append(", vegModeSelectType=");
        sbW.append(vegModeSelectType);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.image);
        CTA cta = this.cta;
        if (cta == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cta.writeToParcel(parcel, i2);
        }
        Iterator itR = x0.r(this.options, parcel);
        while (itR.hasNext()) {
            ((Options) itR.next()).writeToParcel(parcel, i2);
        }
        this.vegModeUserPrefOption.writeToParcel(parcel, i2);
        parcel.writeString(this.vegModeSelectType.name());
    }
}

package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/ContentBlockV2;", "Landroid/os/Parcelable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContentBlockV2 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ContentBlockV2> CREATOR = new in.swiggy.android.trackkit.models.a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81594a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f81595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CtaBlock f81596d;

    public ContentBlockV2(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, ArrayList arrayList, CtaBlock ctaBlock) {
        doTextInfoV2.getClass();
        doTextInfoV3.getClass();
        this.f81594a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f81595c = arrayList;
        this.f81596d = ctaBlock;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentBlockV2)) {
            return false;
        }
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj;
        return Intrinsics.e(this.f81594a, contentBlockV2.f81594a) && Intrinsics.e(this.b, contentBlockV2.b) && this.f81595c.equals(contentBlockV2.f81595c) && Intrinsics.e(this.f81596d, contentBlockV2.f81596d);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f81595c, n0.a(this.b, this.f81594a.hashCode() * 31, 31), 31);
        CtaBlock ctaBlock = this.f81596d;
        return iC + (ctaBlock == null ? 0 : ctaBlock.hashCode());
    }

    public final String toString() {
        return "ContentBlockV2(text=" + this.f81594a + ", subText=" + this.b + ", contentList=" + this.f81595c + ", cta=" + this.f81596d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f81594a, i2);
        parcel.writeParcelable(this.b, i2);
        ArrayList arrayList = this.f81595c;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) it.next(), i2);
        }
        CtaBlock ctaBlock = this.f81596d;
        if (ctaBlock == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ctaBlock.writeToParcel(parcel, i2);
        }
    }
}

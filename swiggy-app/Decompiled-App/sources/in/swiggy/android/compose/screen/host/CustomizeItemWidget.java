package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/CustomizeItemWidget;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CustomizeItemWidget implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CustomizeItemWidget> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GiftCardPreviewCard f33900a;
    public final ThemeSelectorCard b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecipientToggleCard f33901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MobileNumberCard f33902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MessageCard f33903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ActionBarCard f33904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f33905g;

    public CustomizeItemWidget(GiftCardPreviewCard giftCardPreviewCard, ThemeSelectorCard themeSelectorCard, RecipientToggleCard recipientToggleCard, MobileNumberCard mobileNumberCard, MessageCard messageCard, ActionBarCard actionBarCard, ArrayList arrayList) {
        giftCardPreviewCard.getClass();
        themeSelectorCard.getClass();
        recipientToggleCard.getClass();
        mobileNumberCard.getClass();
        messageCard.getClass();
        actionBarCard.getClass();
        this.f33900a = giftCardPreviewCard;
        this.b = themeSelectorCard;
        this.f33901c = recipientToggleCard;
        this.f33902d = mobileNumberCard;
        this.f33903e = messageCard;
        this.f33904f = actionBarCard;
        this.f33905g = arrayList;
    }

    public final MobileNumberInput a(RecipientType recipientType) {
        MobileNumberInput mobileNumberInput;
        recipientType.getClass();
        RecipientOption recipientOptionB = b(recipientType);
        if (recipientOptionB == null || (mobileNumberInput = recipientOptionB.f34562e) == null) {
            return null;
        }
        if (StringsKt.T(mobileNumberInput.f34551a) && StringsKt.T(mobileNumberInput.b)) {
            return null;
        }
        return mobileNumberInput;
    }

    public final RecipientOption b(RecipientType recipientType) {
        Object next;
        recipientType.getClass();
        Iterator it = this.f33901c.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((RecipientOption) next).f34559a == recipientType) {
                return (RecipientOption) next;
            }
        }
        next = null;
        return (RecipientOption) next;
    }

    public final List c(RecipientType recipientType) {
        recipientType.getClass();
        RecipientOption recipientOptionB = b(recipientType);
        ArrayList arrayList = recipientOptionB != null ? recipientOptionB.f34561d : null;
        return arrayList == null ? EmptyList.f87280a : arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomizeItemWidget)) {
            return false;
        }
        CustomizeItemWidget customizeItemWidget = (CustomizeItemWidget) obj;
        return Intrinsics.e(this.f33900a, customizeItemWidget.f33900a) && Intrinsics.e(this.b, customizeItemWidget.b) && Intrinsics.e(this.f33901c, customizeItemWidget.f33901c) && Intrinsics.e(this.f33902d, customizeItemWidget.f33902d) && Intrinsics.e(this.f33903e, customizeItemWidget.f33903e) && Intrinsics.e(this.f33904f, customizeItemWidget.f33904f) && this.f33905g.equals(customizeItemWidget.f33905g);
    }

    public final int hashCode() {
        return this.f33905g.hashCode() + androidx.camera.camera2.internal.l.d((this.f33903e.hashCode() + defpackage.w.b((this.f33901c.hashCode() + ((this.b.hashCode() + (this.f33900a.hashCode() * 31)) * 31)) * 31, 31, this.f33902d.f34550a)) * 31, 31, this.f33904f.f33850a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomizeItemWidget(giftCard=");
        sb.append(this.f33900a);
        sb.append(", themeSelector=");
        sb.append(this.b);
        sb.append(", recipientSelection=");
        sb.append(this.f33901c);
        sb.append(", mobileNumber=");
        sb.append(this.f33902d);
        sb.append(", messageCard=");
        sb.append(this.f33903e);
        sb.append(", actionBar=");
        sb.append(this.f33904f);
        sb.append(", themeMessageMap=");
        return androidx.activity.a.l(")", sb, this.f33905g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        this.f33900a.writeToParcel(parcel, i2);
        this.b.writeToParcel(parcel, i2);
        this.f33901c.writeToParcel(parcel, i2);
        MobileNumberCard mobileNumberCard = this.f33902d;
        mobileNumberCard.getClass();
        parcel.writeString(mobileNumberCard.f34550a);
        this.f33903e.writeToParcel(parcel, i2);
        this.f33904f.writeToParcel(parcel, i2);
        ArrayList arrayList = this.f33905g;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ThemeMap) it.next()).writeToParcel(parcel, i2);
        }
    }
}

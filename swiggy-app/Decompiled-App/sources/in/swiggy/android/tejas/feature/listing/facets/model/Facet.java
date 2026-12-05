package in.swiggy.android.tejas.feature.listing.facets.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'(R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/facets/model/Facet;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "value", "o", EntityTileTextContainer.TITLE, "n", "getTitle$annotations", "()V", "operator", "h", "subtitle", "m", "", "selected", "Z", "j", "()Z", "openFilter", "g", "Lin/swiggy/android/tejas/feature/listing/facets/model/MultiLevelFacetType;", "facetType", "Lin/swiggy/android/tejas/feature/listing/facets/model/MultiLevelFacetType;", "c", "()Lin/swiggy/android/tejas/feature/listing/facets/model/MultiLevelFacetType;", "icon", "e", "selectedIcon", "l", "", "ranking", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class Facet implements Parcelable {

    @SerializedName("type")
    @NotNull
    private final MultiLevelFacetType facetType;

    @SerializedName("facetIcon")
    private final String icon;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("openFilter")
    private final boolean openFilter;

    @SerializedName("operator")
    private final String operator;

    @SerializedName("ranking")
    private final Integer ranking;

    @SerializedName("selected")
    private final boolean selected;

    @SerializedName("selectedIcon")
    private final String selectedIcon;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    @NotNull
    private final String title;

    @SerializedName("value")
    @NotNull
    private final String value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<Facet> CREATOR = new c();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.systemcheck.tools.c(18)), null, null, null};

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.listing.facets.model.Facet", aVar, 11);
            l1Var.k("id", false);
            l1Var.k("value", true);
            l1Var.k(Constants.ScionAnalytics.PARAM_LABEL, true);
            l1Var.k("operator", true);
            l1Var.k("subtitle", true);
            l1Var.k("selected", true);
            l1Var.k("openFilter", true);
            l1Var.k("facetType", true);
            l1Var.k("icon", true);
            l1Var.k("selectedIcon", true);
            l1Var.k("ranking", true);
            descriptor = l1Var;
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            Lazy[] lazyArr = Facet.$childSerializers;
            z1 z1Var = z1.f88597a;
            kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
            return new KSerializer[]{z1Var, z1Var, z1Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), hVar, hVar, lazyArr[7].getF87262a(), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(o0.f88561a)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            Lazy[] lazyArr;
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr2 = Facet.$childSerializers;
            Integer num = null;
            String str = null;
            String str2 = null;
            boolean z = true;
            MultiLevelFacetType multiLevelFacetType = null;
            int i2 = 0;
            String strM = null;
            String strM2 = null;
            String strM3 = null;
            String str3 = null;
            String str4 = null;
            boolean z2 = false;
            boolean z3 = false;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                switch (iO) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        lazyArr = lazyArr2;
                        strM = aVarB.m(serialDescriptor, 0);
                        i2 |= 1;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    case 1:
                        strM2 = aVarB.m(serialDescriptor, 1);
                        i2 |= 2;
                        lazyArr2 = lazyArr2;
                        break;
                    case 2:
                        strM3 = aVarB.m(serialDescriptor, 2);
                        i2 |= 4;
                        lazyArr2 = lazyArr2;
                        break;
                    case 3:
                        lazyArr = lazyArr2;
                        str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                        i2 |= 8;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    case 4:
                        lazyArr = lazyArr2;
                        str4 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str4);
                        i2 |= 16;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    case 5:
                        z2 = aVarB.z(serialDescriptor, 5);
                        i2 |= 32;
                        lazyArr2 = lazyArr2;
                        break;
                    case 6:
                        z3 = aVarB.z(serialDescriptor, 6);
                        i2 |= 64;
                        lazyArr2 = lazyArr2;
                        break;
                    case 7:
                        lazyArr = lazyArr2;
                        multiLevelFacetType = (MultiLevelFacetType) aVarB.x(serialDescriptor, 7, (kotlinx.serialization.b) lazyArr[7].getF87262a(), multiLevelFacetType);
                        i2 |= 128;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    case 8:
                        lazyArr = lazyArr2;
                        str2 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str2);
                        i2 |= 256;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    case 9:
                        lazyArr = lazyArr2;
                        str = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str);
                        i2 |= 512;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    case 10:
                        lazyArr = lazyArr2;
                        num = (Integer) aVarB.n(serialDescriptor, 10, o0.f88561a, num);
                        i2 |= 1024;
                        lazyArr2 = lazyArr;
                        z = z;
                        break;
                    default:
                        com.google.gson.internal.c.f(iO);
                        return null;
                }
            }
            aVarB.c(serialDescriptor);
            return new Facet(i2, strM, strM2, strM3, str3, str4, z2, z3, multiLevelFacetType, str2, str, num);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            Facet facet = (Facet) obj;
            facet.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            Facet.p(facet, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new Facet(string, string2, string3, string4, string5, z, parcel.readInt() != 0, MultiLevelFacetType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Facet[i2];
        }
    }

    public /* synthetic */ Facet(int i2, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, MultiLevelFacetType multiLevelFacetType, String str6, String str7, Integer num) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        if ((i2 & 2) == 0) {
            this.value = "";
        } else {
            this.value = str2;
        }
        if ((i2 & 4) == 0) {
            this.title = "";
        } else {
            this.title = str3;
        }
        if ((i2 & 8) == 0) {
            this.operator = null;
        } else {
            this.operator = str4;
        }
        if ((i2 & 16) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = str5;
        }
        if ((i2 & 32) == 0) {
            this.selected = false;
        } else {
            this.selected = z;
        }
        if ((i2 & 64) == 0) {
            this.openFilter = false;
        } else {
            this.openFilter = z2;
        }
        if ((i2 & 128) == 0) {
            this.facetType = MultiLevelFacetType.FACET_TYPE_QUICK;
        } else {
            this.facetType = multiLevelFacetType;
        }
        if ((i2 & 256) == 0) {
            this.icon = null;
        } else {
            this.icon = str6;
        }
        if ((i2 & 512) == 0) {
            this.selectedIcon = null;
        } else {
            this.selectedIcon = str7;
        }
        if ((i2 & 1024) == 0) {
            this.ranking = null;
        } else {
            this.ranking = num;
        }
    }

    public static Facet b(Facet facet, boolean z, int i2) {
        String str = facet.id;
        String str2 = facet.value;
        String str3 = facet.title;
        String str4 = facet.operator;
        String str5 = facet.subtitle;
        if ((i2 & 32) != 0) {
            z = facet.selected;
        }
        boolean z2 = facet.openFilter;
        MultiLevelFacetType multiLevelFacetType = facet.facetType;
        String str6 = facet.icon;
        String str7 = facet.selectedIcon;
        Integer num = facet.ranking;
        facet.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        multiLevelFacetType.getClass();
        return new Facet(str, str2, str3, str4, str5, z, z2, multiLevelFacetType, str6, str7, num);
    }

    public static final /* synthetic */ void p(Facet facet, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        bVar.z(serialDescriptor, 0, facet.id);
        if (bVar.o(serialDescriptor) || !Intrinsics.e(facet.value, "")) {
            bVar.z(serialDescriptor, 1, facet.value);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(facet.title, "")) {
            bVar.z(serialDescriptor, 2, facet.title);
        }
        if (bVar.o(serialDescriptor) || facet.operator != null) {
            bVar.i(serialDescriptor, 3, z1.f88597a, facet.operator);
        }
        if (bVar.o(serialDescriptor) || facet.subtitle != null) {
            bVar.i(serialDescriptor, 4, z1.f88597a, facet.subtitle);
        }
        if (bVar.o(serialDescriptor) || facet.selected) {
            bVar.y(serialDescriptor, 5, facet.selected);
        }
        if (bVar.o(serialDescriptor) || facet.openFilter) {
            bVar.y(serialDescriptor, 6, facet.openFilter);
        }
        if (bVar.o(serialDescriptor) || facet.facetType != MultiLevelFacetType.FACET_TYPE_QUICK) {
            bVar.C(serialDescriptor, 7, lazyArr[7].getF87262a(), facet.facetType);
        }
        if (bVar.o(serialDescriptor) || facet.icon != null) {
            bVar.i(serialDescriptor, 8, z1.f88597a, facet.icon);
        }
        if (bVar.o(serialDescriptor) || facet.selectedIcon != null) {
            bVar.i(serialDescriptor, 9, z1.f88597a, facet.selectedIcon);
        }
        if (!bVar.o(serialDescriptor) && facet.ranking == null) {
            return;
        }
        bVar.i(serialDescriptor, 10, o0.f88561a, facet.ranking);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final MultiLevelFacetType getFacetType() {
        return this.facetType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Facet.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.e(this.id, ((Facet) obj).id);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getOpenFilter() {
        return this.openFilter;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOperator() {
        return this.operator;
    }

    public final int hashCode() {
        return this.id.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getRanking() {
        return this.ranking;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSelectedIcon() {
        return this.selectedIcon;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.value;
        String str3 = this.title;
        String str4 = this.operator;
        String str5 = this.subtitle;
        boolean z = this.selected;
        boolean z2 = this.openFilter;
        MultiLevelFacetType multiLevelFacetType = this.facetType;
        String str6 = this.icon;
        String str7 = this.selectedIcon;
        Integer num = this.ranking;
        StringBuilder sbW = w.w("Facet(id=", str, ", value=", str2, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", operator=", str4, ", subtitle=");
        androidx.compose.ui.unit.a.A(sbW, str5, ", selected=", z, ", openFilter=");
        sbW.append(z2);
        sbW.append(", facetType=");
        sbW.append(multiLevelFacetType);
        sbW.append(", icon=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", selectedIcon=", str7, ", ranking=");
        return a1.l(sbW, num, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.value);
        parcel.writeString(this.title);
        parcel.writeString(this.operator);
        parcel.writeString(this.subtitle);
        parcel.writeInt(this.selected ? 1 : 0);
        parcel.writeInt(this.openFilter ? 1 : 0);
        parcel.writeString(this.facetType.name());
        parcel.writeString(this.icon);
        parcel.writeString(this.selectedIcon);
        Integer num = this.ranking;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.listing.facets.model.Facet$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public Facet(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, MultiLevelFacetType multiLevelFacetType, String str6, String str7, Integer num) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        multiLevelFacetType.getClass();
        this.id = str;
        this.value = str2;
        this.title = str3;
        this.operator = str4;
        this.subtitle = str5;
        this.selected = z;
        this.openFilter = z2;
        this.facetType = multiLevelFacetType;
        this.icon = str6;
        this.selectedIcon = str7;
        this.ranking = num;
    }

    public /* synthetic */ Facet(String str, String str2, int i2, String str3, boolean z) {
        this(str, (i2 & 2) != 0 ? "" : str2, str3, null, null, (i2 & 32) != 0 ? false : z, false, MultiLevelFacetType.FACET_TYPE_QUICK, null, null, null);
    }
}

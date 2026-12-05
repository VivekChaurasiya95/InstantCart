package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0002mlB¹\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fBÑ\u0001\b\u0010\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\t\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001e\u0010$J\r\u0010%\u001a\u00020 ¢\u0006\u0004\b%\u0010&J\u001d\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020 ¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b0\u0010.J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b5\u0010.J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\tHÆ\u0003¢\u0006\u0004\b6\u00104J\u0010\u00107\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b9\u00108J\u0010\u0010:\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b:\u00108J\u0012\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b;\u0010.J\u0010\u0010<\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b<\u0010.J\u0012\u0010=\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00190\tHÆ\u0003¢\u0006\u0004\bA\u00104J\u0010\u0010B\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bB\u0010.J\u0012\u0010C\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bC\u0010DJÖ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bG\u0010.J\u0010\u0010H\u001a\u00020 HÖ\u0001¢\u0006\u0004\bH\u0010&J\u001a\u0010K\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bK\u0010LJ'\u0010T\u001a\u00020*2\u0006\u0010M\u001a\u00020\u00002\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020PH\u0001¢\u0006\u0004\bR\u0010SR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010U\u001a\u0004\bV\u0010.R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010U\u001a\u0004\bW\u0010.R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010U\u001a\u0004\bX\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010Y\u001a\u0004\bZ\u00102R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010[\u001a\u0004\b\\\u00104R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010U\u001a\u0004\b]\u0010.R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010[\u001a\u0004\b^\u00104R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010_\u001a\u0004\b`\u00108R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010_\u001a\u0004\b\u0011\u00108R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010_\u001a\u0004\ba\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bb\u0010.R\u0017\u0010\u0014\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010U\u001a\u0004\bc\u0010.R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010d\u001a\u0004\be\u0010>R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010f\u001a\u0004\bg\u0010@R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010[\u001a\u0004\bh\u00104R\u0017\u0010\u001b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010U\u001a\u0004\bi\u0010.R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010j\u001a\u0004\bk\u0010D¨\u0006n"}, d2 = {"Lin/swiggy/android/instamart_base/product/InstamartProduct;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "productId", "displayName", "brand", "Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "listingVariantInfo", "", "Lin/swiggy/android/instamart_base/product/Variation;", "variations", "sourcingInfo", "Lin/swiggy/android/instamart_base/product/Badge;", "badges", "", "inStock", "isAvailable", "showQuantity", "parentProductId", "uniqueItemId", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "imageBackground", "Lin/swiggy/android/instamart_base/product/Cta;", "viewSimilarCta", "Lin/swiggy/android/instamart_base/product/CalloutInfo;", "callouts", "overlayImageText", "Lin/swiggy/android/instamart_base/product/ItemCustomization;", "itemCustomization", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/ListingVariantInfo;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Lin/swiggy/android/instamart_base/product/Cta;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/ItemCustomization;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/ListingVariantInfo;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Lin/swiggy/android/instamart_base/product/Cta;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/ItemCustomization;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "()Z", "component9", "component10", "component11", "component12", "component13", "()Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "component14", "()Lin/swiggy/android/instamart_base/product/Cta;", "component15", "component16", "component17", "()Lin/swiggy/android/instamart_base/product/ItemCustomization;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/ListingVariantInfo;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Lin/swiggy/android/instamart_base/product/Cta;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/ItemCustomization;)Lin/swiggy/android/instamart_base/product/InstamartProduct;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/InstamartProduct;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getProductId", "getDisplayName", "getBrand", "Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "getListingVariantInfo", "Ljava/util/List;", "getVariations", "getSourcingInfo", "getBadges", "Z", "getInStock", "getShowQuantity", "getParentProductId", "getUniqueItemId", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "getImageBackground", "Lin/swiggy/android/instamart_base/product/Cta;", "getViewSimilarCta", "getCallouts", "getOverlayImageText", "Lin/swiggy/android/instamart_base/product/ItemCustomization;", "getItemCustomization", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartProduct implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    private final List<Badge> badges;

    @NotNull
    private final String brand;

    @NotNull
    private final List<CalloutInfo> callouts;

    @NotNull
    private final String displayName;
    private final BackgroundGradient imageBackground;
    private final boolean inStock;
    private final boolean isAvailable;
    private final ItemCustomization itemCustomization;
    private final ListingVariantInfo listingVariantInfo;

    @NotNull
    private final String overlayImageText;
    private final String parentProductId;

    @NotNull
    private final String productId;
    private final boolean showQuantity;

    @NotNull
    private final String sourcingInfo;

    @NotNull
    private final String uniqueItemId;

    @NotNull
    private final List<Variation> variations;
    private final Cta viewSimilarCta;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<InstamartProduct> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/InstamartProduct$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/InstamartProduct;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartProduct$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<InstamartProduct> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InstamartProduct createFromParcel(Parcel parcel) {
            String str;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ListingVariantInfo listingVariantInfoCreateFromParcel = parcel.readInt() == 0 ? null : ListingVariantInfo.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            boolean z = false;
            int iA = 0;
            while (iA != i2) {
                iA = h.a(Variation.CREATOR, parcel, arrayList, iA, 1);
            }
            String string4 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            int iA2 = 0;
            while (iA2 != i3) {
                iA2 = h.a(Badge.CREATOR, parcel, arrayList2, iA2, 1);
            }
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() != 0) {
                z = true;
            }
            boolean z2 = parcel.readInt() != 0 ? true : z;
            BackgroundGradient backgroundGradientCreateFromParcel = null;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                backgroundGradientCreateFromParcel = BackgroundGradient.CREATOR.createFromParcel(parcel);
            }
            BackgroundGradient backgroundGradient = backgroundGradientCreateFromParcel;
            Cta ctaCreateFromParcel = parcel.readInt() == 0 ? null : Cta.CREATOR.createFromParcel(parcel);
            int i4 = parcel.readInt();
            boolean z3 = z2;
            ArrayList arrayList3 = new ArrayList(i4);
            int iA3 = 0;
            while (true) {
                str = string2;
                if (iA3 == i4) {
                    break;
                }
                iA3 = h.a(CalloutInfo.CREATOR, parcel, arrayList3, iA3, 1);
                string2 = str;
                string3 = string3;
            }
            return new InstamartProduct(string, str, string3, listingVariantInfoCreateFromParcel, arrayList, string4, arrayList2, z, z, z3, string5, string6, backgroundGradient, ctaCreateFromParcel, arrayList3, parcel.readString(), parcel.readInt() == 0 ? null : ItemCustomization.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InstamartProduct[] newArray(int i2) {
            return new InstamartProduct[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(18)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(19)), null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(20)), null, null};
    }

    public InstamartProduct(int i2, String str, String str2, String str3, ListingVariantInfo listingVariantInfo, List list, String str4, List list2, boolean z, boolean z2, boolean z3, String str5, String str6, BackgroundGradient backgroundGradient, Cta cta, List list3, String str7, ItemCustomization itemCustomization, u1 u1Var) {
        if (1023 != (i2 & 1023)) {
            a2.b(i2, 1023, InstamartProduct$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.productId = str;
        this.displayName = str2;
        this.brand = str3;
        this.listingVariantInfo = listingVariantInfo;
        this.variations = list;
        this.sourcingInfo = str4;
        this.badges = list2;
        this.inStock = z;
        this.isAvailable = z2;
        this.showQuantity = z3;
        if ((i2 & 1024) == 0) {
            this.parentProductId = null;
        } else {
            this.parentProductId = str5;
        }
        this.uniqueItemId = (i2 & Barcode.FORMAT_PDF417) == 0 ? androidx.compose.ui.unit.a.g() : str6;
        if ((i2 & 4096) == 0) {
            this.imageBackground = null;
        } else {
            this.imageBackground = backgroundGradient;
        }
        if ((i2 & 8192) == 0) {
            this.viewSimilarCta = null;
        } else {
            this.viewSimilarCta = cta;
        }
        this.callouts = (i2 & 16384) == 0 ? EmptyList.f87280a : list3;
        this.overlayImageText = (32768 & i2) == 0 ? "" : str7;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
            this.itemCustomization = null;
        } else {
            this.itemCustomization = itemCustomization;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(Variation$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(Badge$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(CalloutInfo$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstamartProduct copy$default(InstamartProduct instamartProduct, String str, String str2, String str3, ListingVariantInfo listingVariantInfo, List list, String str4, List list2, boolean z, boolean z2, boolean z3, String str5, String str6, BackgroundGradient backgroundGradient, Cta cta, List list3, String str7, ItemCustomization itemCustomization, int i2, Object obj) {
        ItemCustomization itemCustomization2;
        String str8;
        String str9 = (i2 & 1) != 0 ? instamartProduct.productId : str;
        String str10 = (i2 & 2) != 0 ? instamartProduct.displayName : str2;
        String str11 = (i2 & 4) != 0 ? instamartProduct.brand : str3;
        ListingVariantInfo listingVariantInfo2 = (i2 & 8) != 0 ? instamartProduct.listingVariantInfo : listingVariantInfo;
        List list4 = (i2 & 16) != 0 ? instamartProduct.variations : list;
        String str12 = (i2 & 32) != 0 ? instamartProduct.sourcingInfo : str4;
        List list5 = (i2 & 64) != 0 ? instamartProduct.badges : list2;
        boolean z4 = (i2 & 128) != 0 ? instamartProduct.inStock : z;
        boolean z5 = (i2 & 256) != 0 ? instamartProduct.isAvailable : z2;
        boolean z6 = (i2 & 512) != 0 ? instamartProduct.showQuantity : z3;
        String str13 = (i2 & 1024) != 0 ? instamartProduct.parentProductId : str5;
        String str14 = (i2 & Barcode.FORMAT_PDF417) != 0 ? instamartProduct.uniqueItemId : str6;
        BackgroundGradient backgroundGradient2 = (i2 & 4096) != 0 ? instamartProduct.imageBackground : backgroundGradient;
        Cta cta2 = (i2 & 8192) != 0 ? instamartProduct.viewSimilarCta : cta;
        String str15 = str9;
        List list6 = (i2 & 16384) != 0 ? instamartProduct.callouts : list3;
        String str16 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? instamartProduct.overlayImageText : str7;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            str8 = str16;
            itemCustomization2 = instamartProduct.itemCustomization;
        } else {
            itemCustomization2 = itemCustomization;
            str8 = str16;
        }
        return instamartProduct.copy(str15, str10, str11, listingVariantInfo2, list4, str12, list5, z4, z5, z6, str13, str14, backgroundGradient2, cta2, list6, str8, itemCustomization2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0080  */
    public static final void write$Self$instamart_base(InstamartProduct self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.productId);
        output.z(serialDesc, 1, self.displayName);
        output.z(serialDesc, 2, self.brand);
        output.i(serialDesc, 3, ListingVariantInfo$$serializer.INSTANCE, self.listingVariantInfo);
        output.C(serialDesc, 4, lazyArr[4].getF87262a(), self.variations);
        output.z(serialDesc, 5, self.sourcingInfo);
        output.C(serialDesc, 6, lazyArr[6].getF87262a(), self.badges);
        output.y(serialDesc, 7, self.inStock);
        output.y(serialDesc, 8, self.isAvailable);
        output.y(serialDesc, 9, self.showQuantity);
        if (output.o(serialDesc) || self.parentProductId != null) {
            output.i(serialDesc, 10, z1.f88597a, self.parentProductId);
        }
        if (output.o(serialDesc)) {
            output.z(serialDesc, 11, self.uniqueItemId);
        } else {
            String str = self.uniqueItemId;
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str, string)) {
                output.z(serialDesc, 11, self.uniqueItemId);
            }
        }
        if (output.o(serialDesc) || self.imageBackground != null) {
            output.i(serialDesc, 12, BackgroundGradient$$serializer.INSTANCE, self.imageBackground);
        }
        if (output.o(serialDesc) || self.viewSimilarCta != null) {
            output.i(serialDesc, 13, Cta$$serializer.INSTANCE, self.viewSimilarCta);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.callouts, EmptyList.f87280a)) {
            output.C(serialDesc, 14, lazyArr[14].getF87262a(), self.callouts);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.overlayImageText, "")) {
            output.z(serialDesc, 15, self.overlayImageText);
        }
        if (!output.o(serialDesc) && self.itemCustomization == null) {
            return;
        }
        output.i(serialDesc, 16, ItemCustomization$$serializer.INSTANCE, self.itemCustomization);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowQuantity() {
        return this.showQuantity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getParentProductId() {
        return this.parentProductId;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUniqueItemId() {
        return this.uniqueItemId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final BackgroundGradient getImageBackground() {
        return this.imageBackground;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Cta getViewSimilarCta() {
        return this.viewSimilarCta;
    }

    @NotNull
    public final List<CalloutInfo> component15() {
        return this.callouts;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOverlayImageText() {
        return this.overlayImageText;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ItemCustomization getItemCustomization() {
        return this.itemCustomization;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ListingVariantInfo getListingVariantInfo() {
        return this.listingVariantInfo;
    }

    @NotNull
    public final List<Variation> component5() {
        return this.variations;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSourcingInfo() {
        return this.sourcingInfo;
    }

    @NotNull
    public final List<Badge> component7() {
        return this.badges;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getInStock() {
        return this.inStock;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public final InstamartProduct copy(@NotNull String productId, @NotNull String displayName, @NotNull String brand, ListingVariantInfo listingVariantInfo, @NotNull List<Variation> variations, @NotNull String sourcingInfo, @NotNull List<Badge> badges, boolean inStock, boolean isAvailable, boolean showQuantity, String parentProductId, @NotNull String uniqueItemId, BackgroundGradient imageBackground, Cta viewSimilarCta, @NotNull List<CalloutInfo> callouts, @NotNull String overlayImageText, ItemCustomization itemCustomization) {
        productId.getClass();
        displayName.getClass();
        brand.getClass();
        variations.getClass();
        sourcingInfo.getClass();
        badges.getClass();
        uniqueItemId.getClass();
        callouts.getClass();
        overlayImageText.getClass();
        return new InstamartProduct(productId, displayName, brand, listingVariantInfo, variations, sourcingInfo, badges, inStock, isAvailable, showQuantity, parentProductId, uniqueItemId, imageBackground, viewSimilarCta, callouts, overlayImageText, itemCustomization);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartProduct)) {
            return false;
        }
        InstamartProduct instamartProduct = (InstamartProduct) other;
        return Intrinsics.e(this.productId, instamartProduct.productId) && Intrinsics.e(this.displayName, instamartProduct.displayName) && Intrinsics.e(this.brand, instamartProduct.brand) && Intrinsics.e(this.listingVariantInfo, instamartProduct.listingVariantInfo) && Intrinsics.e(this.variations, instamartProduct.variations) && Intrinsics.e(this.sourcingInfo, instamartProduct.sourcingInfo) && Intrinsics.e(this.badges, instamartProduct.badges) && this.inStock == instamartProduct.inStock && this.isAvailable == instamartProduct.isAvailable && this.showQuantity == instamartProduct.showQuantity && Intrinsics.e(this.parentProductId, instamartProduct.parentProductId) && Intrinsics.e(this.uniqueItemId, instamartProduct.uniqueItemId) && Intrinsics.e(this.imageBackground, instamartProduct.imageBackground) && Intrinsics.e(this.viewSimilarCta, instamartProduct.viewSimilarCta) && Intrinsics.e(this.callouts, instamartProduct.callouts) && Intrinsics.e(this.overlayImageText, instamartProduct.overlayImageText) && Intrinsics.e(this.itemCustomization, instamartProduct.itemCustomization);
    }

    @NotNull
    public final List<Badge> getBadges() {
        return this.badges;
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final List<CalloutInfo> getCallouts() {
        return this.callouts;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    public final BackgroundGradient getImageBackground() {
        return this.imageBackground;
    }

    public final boolean getInStock() {
        return this.inStock;
    }

    public final ItemCustomization getItemCustomization() {
        return this.itemCustomization;
    }

    public final ListingVariantInfo getListingVariantInfo() {
        return this.listingVariantInfo;
    }

    @NotNull
    public final String getOverlayImageText() {
        return this.overlayImageText;
    }

    public final String getParentProductId() {
        return this.parentProductId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getShowQuantity() {
        return this.showQuantity;
    }

    @NotNull
    public final String getSourcingInfo() {
        return this.sourcingInfo;
    }

    @NotNull
    public final String getUniqueItemId() {
        return this.uniqueItemId;
    }

    @NotNull
    public final List<Variation> getVariations() {
        return this.variations;
    }

    public final Cta getViewSimilarCta() {
        return this.viewSimilarCta;
    }

    public int hashCode() {
        int iB = w.b(w.b(this.productId.hashCode() * 31, 31, this.displayName), 31, this.brand);
        ListingVariantInfo listingVariantInfo = this.listingVariantInfo;
        int iC = w.c(w.c(w.c(l.d(w.b(l.d((iB + (listingVariantInfo == null ? 0 : listingVariantInfo.hashCode())) * 31, 31, this.variations), 31, this.sourcingInfo), 31, this.badges), 31, this.inStock), 31, this.isAvailable), 31, this.showQuantity);
        String str = this.parentProductId;
        int iB2 = w.b((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.uniqueItemId);
        BackgroundGradient backgroundGradient = this.imageBackground;
        int iHashCode = (iB2 + (backgroundGradient == null ? 0 : backgroundGradient.hashCode())) * 31;
        Cta cta = this.viewSimilarCta;
        int iB3 = w.b(l.d((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.callouts), 31, this.overlayImageText);
        ItemCustomization itemCustomization = this.itemCustomization;
        return iB3 + (itemCustomization != null ? itemCustomization.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        String str = this.productId;
        String str2 = this.displayName;
        String str3 = this.brand;
        ListingVariantInfo listingVariantInfo = this.listingVariantInfo;
        List<Variation> list = this.variations;
        String str4 = this.sourcingInfo;
        List<Badge> list2 = this.badges;
        boolean z = this.inStock;
        boolean z2 = this.isAvailable;
        boolean z3 = this.showQuantity;
        String str5 = this.parentProductId;
        String str6 = this.uniqueItemId;
        BackgroundGradient backgroundGradient = this.imageBackground;
        Cta cta = this.viewSimilarCta;
        List<CalloutInfo> list3 = this.callouts;
        String str7 = this.overlayImageText;
        ItemCustomization itemCustomization = this.itemCustomization;
        StringBuilder sbW = w.w("InstamartProduct(productId=", str, ", displayName=", str2, ", brand=");
        sbW.append(str3);
        sbW.append(", listingVariantInfo=");
        sbW.append(listingVariantInfo);
        sbW.append(", variations=");
        androidx.activity.a.B(sbW, list, ", sourcingInfo=", str4, ", badges=");
        sbW.append(list2);
        sbW.append(", inStock=");
        sbW.append(z);
        sbW.append(", isAvailable=");
        com.airbnb.lottie.compose.a.A(sbW, z2, ", showQuantity=", z3, ", parentProductId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", uniqueItemId=", str6, ", imageBackground=");
        sbW.append(backgroundGradient);
        sbW.append(", viewSimilarCta=");
        sbW.append(cta);
        sbW.append(", callouts=");
        androidx.activity.a.B(sbW, list3, ", overlayImageText=", str7, ", itemCustomization=");
        sbW.append(itemCustomization);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.productId);
        dest.writeString(this.displayName);
        dest.writeString(this.brand);
        ListingVariantInfo listingVariantInfo = this.listingVariantInfo;
        if (listingVariantInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            listingVariantInfo.writeToParcel(dest, flags);
        }
        Iterator itR = x0.r(this.variations, dest);
        while (itR.hasNext()) {
            ((Variation) itR.next()).writeToParcel(dest, flags);
        }
        dest.writeString(this.sourcingInfo);
        Iterator itR2 = x0.r(this.badges, dest);
        while (itR2.hasNext()) {
            ((Badge) itR2.next()).writeToParcel(dest, flags);
        }
        dest.writeInt(this.inStock ? 1 : 0);
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeInt(this.showQuantity ? 1 : 0);
        dest.writeString(this.parentProductId);
        dest.writeString(this.uniqueItemId);
        BackgroundGradient backgroundGradient = this.imageBackground;
        if (backgroundGradient == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            backgroundGradient.writeToParcel(dest, flags);
        }
        Cta cta = this.viewSimilarCta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        Iterator itR3 = x0.r(this.callouts, dest);
        while (itR3.hasNext()) {
            ((CalloutInfo) itR3.next()).writeToParcel(dest, flags);
        }
        dest.writeString(this.overlayImageText);
        ItemCustomization itemCustomization = this.itemCustomization;
        if (itemCustomization == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            itemCustomization.writeToParcel(dest, flags);
        }
    }

    public InstamartProduct(String str, String str2, String str3, ListingVariantInfo listingVariantInfo, List list, String str4, List list2, boolean z, boolean z2, boolean z3, String str5, String str6, BackgroundGradient backgroundGradient, Cta cta, List list3, String str7, ItemCustomization itemCustomization, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, listingVariantInfo, list, str4, list2, z, z2, z3, (i2 & 1024) != 0 ? null : str5, (i2 & Barcode.FORMAT_PDF417) != 0 ? androidx.compose.ui.unit.a.g() : str6, (i2 & 4096) != 0 ? null : backgroundGradient, (i2 & 8192) != 0 ? null : cta, (i2 & 16384) != 0 ? EmptyList.f87280a : list3, (32768 & i2) != 0 ? "" : str7, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : itemCustomization);
    }

    public InstamartProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, ListingVariantInfo listingVariantInfo, @NotNull List<Variation> list, @NotNull String str4, @NotNull List<Badge> list2, boolean z, boolean z2, boolean z3, String str5, @NotNull String str6, BackgroundGradient backgroundGradient, Cta cta, @NotNull List<CalloutInfo> list3, @NotNull String str7, ItemCustomization itemCustomization) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        str4.getClass();
        list2.getClass();
        str6.getClass();
        list3.getClass();
        str7.getClass();
        this.productId = str;
        this.displayName = str2;
        this.brand = str3;
        this.listingVariantInfo = listingVariantInfo;
        this.variations = list;
        this.sourcingInfo = str4;
        this.badges = list2;
        this.inStock = z;
        this.isAvailable = z2;
        this.showQuantity = z3;
        this.parentProductId = str5;
        this.uniqueItemId = str6;
        this.imageBackground = backgroundGradient;
        this.viewSimilarCta = cta;
        this.callouts = list3;
        this.overlayImageText = str7;
        this.itemCustomization = itemCustomization;
    }
}

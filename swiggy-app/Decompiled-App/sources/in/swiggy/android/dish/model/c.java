package in.swiggy.android.dish.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.h;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0019R,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0010\u0010\n\u001a\u0004\b\u0005\u0010\u000fR \u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u0012\u0004\b\u0015\u0010\n\u001a\u0004\b\r\u0010\u0014¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/dish/model/c;", "", "", "", "", "a", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "isBestSellerFlagWeight$annotations", "()V", "isBestSellerFlagWeight", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "getRankingGroupsDividers$annotations", "rankingGroupsDividers", "Lin/swiggy/android/dish/model/g;", "Lin/swiggy/android/dish/model/g;", "()Lin/swiggy/android/dish/model/g;", "getSearchTypeWeights$annotations", "searchTypeWeights", "Companion", "in/swiggy/android/dish/model/a", "in/swiggy/android/dish/model/b", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f43731d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isBestSellerFlagWeight")
    @NotNull
    private final Map<Boolean, Float> isBestSellerFlagWeight;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("rankingGroupsDividers")
    @NotNull
    private final List<Float> rankingGroupsDividers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("searchTypeWeights")
    @NotNull
    private final g searchTypeWeights;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f43731d = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.discovery.utils.cache.c(5)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.discovery.utils.cache.c(6)), null};
    }

    public c(int i2, Map map, List list, g gVar) {
        this.isBestSellerFlagWeight = (i2 & 1) == 0 ? p0.g(new Pair(Boolean.TRUE, Float.valueOf(1.25f)), new Pair(Boolean.FALSE, Float.valueOf(1.0f))) : map;
        if ((i2 & 2) == 0) {
            this.rankingGroupsDividers = a0.j(Float.valueOf(0.25f), Float.valueOf(0.75f));
        } else {
            this.rankingGroupsDividers = list;
        }
        if ((i2 & 4) == 0) {
            this.searchTypeWeights = new g(0);
        } else {
            this.searchTypeWeights = gVar;
        }
    }

    public static final void d(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        boolean zO = bVar.o(serialDescriptor);
        Lazy[] lazyArr = f43731d;
        if (zO || !Intrinsics.e(cVar.isBestSellerFlagWeight, p0.g(new Pair(Boolean.TRUE, Float.valueOf(1.25f)), new Pair(Boolean.FALSE, Float.valueOf(1.0f))))) {
            bVar.C(serialDescriptor, 0, (h) lazyArr[0].getF87262a(), cVar.isBestSellerFlagWeight);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(cVar.rankingGroupsDividers, a0.j(Float.valueOf(0.25f), Float.valueOf(0.75f)))) {
            bVar.C(serialDescriptor, 1, (h) lazyArr[1].getF87262a(), cVar.rankingGroupsDividers);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(cVar.searchTypeWeights, new g(0))) {
            return;
        }
        bVar.C(serialDescriptor, 2, e.f43735a, cVar.searchTypeWeights);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getRankingGroupsDividers() {
        return this.rankingGroupsDividers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final g getSearchTypeWeights() {
        return this.searchTypeWeights;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Map getIsBestSellerFlagWeight() {
        return this.isBestSellerFlagWeight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.isBestSellerFlagWeight, cVar.isBestSellerFlagWeight) && Intrinsics.e(this.rankingGroupsDividers, cVar.rankingGroupsDividers) && Intrinsics.e(this.searchTypeWeights, cVar.searchTypeWeights);
    }

    public final int hashCode() {
        return this.searchTypeWeights.hashCode() + l.d(this.isBestSellerFlagWeight.hashCode() * 31, 31, this.rankingGroupsDividers);
    }

    public final String toString() {
        return "LocalSearchConfig(isBestSellerFlagWeight=" + this.isBestSellerFlagWeight + ", rankingGroupsDividers=" + this.rankingGroupsDividers + ", searchTypeWeights=" + this.searchTypeWeights + ")";
    }

    public c() {
        this(0);
    }

    public c(int i2) {
        Map<Boolean, Float> mapG = p0.g(new Pair(Boolean.TRUE, Float.valueOf(1.25f)), new Pair(Boolean.FALSE, Float.valueOf(1.0f)));
        List<Float> listJ = a0.j(Float.valueOf(0.25f), Float.valueOf(0.75f));
        g gVar = new g(0);
        listJ.getClass();
        this.isBestSellerFlagWeight = mapG;
        this.rankingGroupsDividers = listJ;
        this.searchTypeWeights = gVar;
    }
}

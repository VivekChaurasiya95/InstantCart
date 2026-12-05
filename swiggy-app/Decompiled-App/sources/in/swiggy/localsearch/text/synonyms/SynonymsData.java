package in.swiggy.localsearch.text.synonyms;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+,B3\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nBG\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ<\u0010\u001c\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R#\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u001b¨\u0006-"}, d2 = {"Lin/swiggy/localsearch/text/synonyms/SynonymsData;", "", "", "", "", "synonyms", "", "", "indices", "<init>", "(Ljava/util/Collection;Ljava/util/Map;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/util/Collection;Ljava/util/Map;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$localsearch_release", "(Lin/swiggy/localsearch/text/synonyms/SynonymsData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/util/Collection;", "component2", "()Ljava/util/Map;", "copy", "(Ljava/util/Collection;Ljava/util/Map;)Lin/swiggy/localsearch/text/synonyms/SynonymsData;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Collection;", "getSynonyms", "Ljava/util/Map;", "getIndices", "Companion", "in/swiggy/localsearch/text/synonyms/a", "in/swiggy/localsearch/text/synonyms/b", "localsearch_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SynonymsData {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    public static final b Companion = new b();

    @NotNull
    private final Map<String, Integer> indices;

    @NotNull
    private final Collection<Set<String>> synonyms;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(19)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(20))};
    }

    public SynonymsData(int i2, Collection collection, Map map, u1 u1Var) {
        this.synonyms = (i2 & 1) == 0 ? EmptyList.f87280a : collection;
        if ((i2 & 2) == 0) {
            this.indices = p0.c();
        } else {
            this.indices = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(new e(z1.f88597a, 1), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new r0(z1.f88597a, o0.f88561a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SynonymsData copy$default(SynonymsData synonymsData, Collection collection, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            collection = synonymsData.synonyms;
        }
        if ((i2 & 2) != 0) {
            map = synonymsData.indices;
        }
        return synonymsData.copy(collection, map);
    }

    public static final void write$Self$localsearch_release(SynonymsData self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || !Intrinsics.e(self.synonyms, EmptyList.f87280a)) {
            output.C(serialDesc, 0, lazyArr[0].getF87262a(), self.synonyms);
        }
        if (!output.o(serialDesc) && Intrinsics.e(self.indices, p0.c())) {
            return;
        }
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.indices);
    }

    @NotNull
    public final Collection<Set<String>> component1() {
        return this.synonyms;
    }

    @NotNull
    public final Map<String, Integer> component2() {
        return this.indices;
    }

    @NotNull
    public final SynonymsData copy(@NotNull Collection<? extends Set<String>> synonyms, @NotNull Map<String, Integer> indices) {
        synonyms.getClass();
        indices.getClass();
        return new SynonymsData(synonyms, indices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SynonymsData)) {
            return false;
        }
        SynonymsData synonymsData = (SynonymsData) other;
        return Intrinsics.e(this.synonyms, synonymsData.synonyms) && Intrinsics.e(this.indices, synonymsData.indices);
    }

    @NotNull
    public final Map<String, Integer> getIndices() {
        return this.indices;
    }

    @NotNull
    public final Collection<Set<String>> getSynonyms() {
        return this.synonyms;
    }

    public int hashCode() {
        return this.indices.hashCode() + (this.synonyms.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "SynonymsData(synonyms=" + this.synonyms + ", indices=" + this.indices + ')';
    }

    public SynonymsData() {
        this((Collection) null, (Map) null, 3, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SynonymsData(@NotNull Collection<? extends Set<String>> collection, @NotNull Map<String, Integer> map) {
        collection.getClass();
        map.getClass();
        this.synonyms = collection;
        this.indices = map;
    }

    public SynonymsData(Collection collection, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : collection, (i2 & 2) != 0 ? p0.c() : map);
    }
}

package in.swiggy.localsearch.config;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f85068c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f85069a;
    public final List b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f85068c = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(17)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(18))};
    }

    public c(int i2, Collection collection, List list) {
        this.f85069a = (i2 & 1) == 0 ? EmptyList.f87280a : collection;
        if ((i2 & 2) == 0) {
            this.b = a0.j(Float.valueOf(0.75f), Float.valueOf(0.25f));
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f85069a, cVar.f85069a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f85069a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSearchConfig(synonyms=");
        sb.append(this.f85069a);
        sb.append(", scoreGroupDividers=");
        return androidx.activity.a.p(sb, this.b, ')');
    }

    public c(Collection collection, List list) {
        collection.getClass();
        list.getClass();
        this.f85069a = collection;
        this.b = list;
    }

    public c(Collection collection) {
        this(collection, a0.j(Float.valueOf(0.75f), Float.valueOf(0.25f)));
    }
}

package androidx.savedstate.serialization.serializers;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class o<T> {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f11984c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new androidx.navigationevent.compose.c(1)), null};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l1 f11985d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f11986a;
    public final List b;

    static {
        l1 l1Var = new l1("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", null, 2);
        l1Var.k(UserMetadata.KEYDATA_FILENAME, false);
        l1Var.k("values", false);
        f11985d = l1Var;
    }

    public /* synthetic */ o(int i2, List list, List list2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, f11985d);
            throw null;
        }
        this.f11986a = list;
        this.b = list2;
    }

    public o(ArrayList arrayList, ArrayList arrayList2) {
        this.f11986a = arrayList;
        this.b = arrayList2;
    }
}

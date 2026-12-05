package in.swiggy.android.addresskit.models;

import in.swiggy.android.accounts.servicelines.o;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/addresskit/models/NudgeActionTarget;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/addresskit/models/f", "LAT", "LNG", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum NudgeActionTarget {
    LAT,
    LNG;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final f Companion = new f();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new o(14));

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return j1.c("in.swiggy.android.addresskit.models.NudgeActionTarget", values(), new String[]{in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE}, new Annotation[][]{null, null});
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}

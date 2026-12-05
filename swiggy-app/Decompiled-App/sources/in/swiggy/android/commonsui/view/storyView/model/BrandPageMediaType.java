package in.swiggy.android.commonsui.view.storyView.model;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/commonsui/view/storyView/model/BrandPageMediaType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/commonsui/view/storyView/model/a", "IMAGE", "LOTTIE", "NONE", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum BrandPageMediaType {
    IMAGE,
    LOTTIE,
    NONE;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(3));

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _init_$_anonymous_() {
        BrandPageMediaType[] brandPageMediaTypeArrValues = values();
        brandPageMediaTypeArrValues.getClass();
        return new b0("in.swiggy.android.commonsui.view.storyView.model.BrandPageMediaType", brandPageMediaTypeArrValues);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}

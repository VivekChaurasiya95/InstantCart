package in.swiggy.android.utils;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.LauncherIconsUtility", f = "LauncherIconsUtility.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, 110, 128, 129}, m = "createShortcut", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LauncherIconsUtility$createShortcut$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f67963a;
    public Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f67965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67966e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherIconsUtility$createShortcut$1(s sVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f67965d = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f67964c = obj;
        this.f67966e |= Integer.MIN_VALUE;
        return this.f67965d.a(this);
    }
}

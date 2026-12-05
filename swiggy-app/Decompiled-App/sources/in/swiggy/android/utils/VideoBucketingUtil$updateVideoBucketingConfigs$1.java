package in.swiggy.android.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class VideoBucketingUtil$updateVideoBucketingConfigs$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        str.getClass();
        ((in.swiggy.android.apputils.r) this.receiver).getClass();
        return Boolean.valueOf(in.swiggy.android.apputils.r.c(iIntValue, iIntValue2, str));
    }
}

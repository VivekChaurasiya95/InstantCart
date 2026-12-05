package defpackage;

import com.bureau.devicefingerprint.models.devicedataholder.LocationInfo;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.DataMapper", f = "DataMapper.kt", l = {GenAiException.ErrorCode.NEEDS_SYSTEM_UPDATE, 623}, m = "getLocationInfo")
public final class aes$while extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f71a;
    public LocationInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f72c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f74e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f75f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f76g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aes$while(f0 f0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f75f = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f74e = obj;
        this.f76g |= Integer.MIN_VALUE;
        return this.f75f.e(this);
    }
}

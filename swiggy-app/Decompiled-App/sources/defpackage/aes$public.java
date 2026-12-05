package defpackage;

import com.bureau.devicefingerprint.models.devicedataholder.LocationInfo;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.DataMapper", f = "DataMapper.kt", l = {640, 640, 641, 664}, m = "getTestLocationInfo")
public final class aes$public extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f65a;
    public LocationInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f66c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f68e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f69f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f70g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aes$public(f0 f0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69f = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f68e = obj;
        this.f70g |= Integer.MIN_VALUE;
        return this.f69f.f(this);
    }
}

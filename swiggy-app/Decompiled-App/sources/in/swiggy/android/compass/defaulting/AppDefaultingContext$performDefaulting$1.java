package in.swiggy.android.compass.defaulting;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compass.defaulting.AppDefaultingContext", f = "AppDefaultingContext.kt", l = {277}, m = "performDefaulting", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppDefaultingContext$performDefaulting$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f33052a;
    public ListBuilder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f33055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33056f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDefaultingContext$performDefaulting$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33055e = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33054d = obj;
        this.f33056f |= Integer.MIN_VALUE;
        return this.f33055e.a(null, null, null, false, null, this);
    }
}

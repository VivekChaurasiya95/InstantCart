package in.swiggy.android.menupage.viewmodel;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel", f = "MenuFragmentViewModel.kt", l = {2938, 2967}, m = "transformResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuFragmentViewModel$transformResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.f f56874a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f56875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f56876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f56877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f56878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56879g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$transformResponse$1(s sVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56878f = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56877e = obj;
        this.f56879g |= Integer.MIN_VALUE;
        return this.f56878f.Y5(null, false, null, this);
    }
}

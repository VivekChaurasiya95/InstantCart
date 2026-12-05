package androidx.compose.runtime.livedata;

import androidx.compose.runtime.h1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.phonepe.intent.sdk.ui.B2BPGActivity;
import in.swiggy.android.compose.instamart.print.viewmodel.m;
import in.swiggy.android.compose.instamart.print.viewmodel.p;
import in.swiggy.android.compose.instamart.print.viewmodel.v;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.fragments.ActiveConversationHalfFragment;
import in.swiggy.android.mvvm.utils.b;
import in.swiggy.android.mvvm.utils.c;
import in.swiggy.android.mvvm.utils.f;
import io.reactivex.k;
import java.util.List;
import kotlinx.coroutines.flow.q0;
import zihjx.cqqlq;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6609a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f6609a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        in.swiggy.android.mvvm.viewmodels.a aVar;
        int i2 = this.f6609a;
        int i3 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((h1) obj2).setValue(obj);
                break;
            case 1:
                B2BPGActivity.irjuc((B2BPGActivity) obj2, (cqqlq) obj);
                break;
            case 2:
                y yVar = (y) obj2;
                int iIntValue = ((Integer) obj).intValue();
                q0 q0Var = yVar.r;
                v vVar = (v) q0Var.getValue();
                if (!(vVar instanceof m)) {
                    if ((vVar instanceof p) || (1 <= iIntValue && iIntValue < 100)) {
                        q0Var.l(null, new p(iIntValue, yVar.C, yVar.V3(), yVar.D));
                    }
                    break;
                }
                break;
            case 3:
                ActiveConversationHalfFragment activeConversationHalfFragment = (ActiveConversationHalfFragment) obj2;
                int i4 = ActiveConversationHalfFragment.e1;
                List list = in.swiggy.android.feature.chatbubble.a.b;
                if (list != null && (aVar = activeConversationHalfFragment.c1) != null) {
                    aVar.H = list;
                    aVar.p4(list);
                    break;
                }
                break;
            case 4:
                ((LifecycleOwner) obj).getLifecycle().addObserver(new b((c) obj2, 0));
                break;
            case 5:
                ((LifecycleOwner) obj).getLifecycle().addObserver(new b((f) obj2, i3));
                break;
            default:
                k kVar = (k) obj2;
                if (!kVar.isDisposed() && obj != null) {
                    kVar.onNext(obj);
                    break;
                }
                break;
        }
    }
}

package in.swiggy.android.mvvm.viewmodels.account;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.fragments.ActiveConversationHalfFragment;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58007a;
    public final /* synthetic */ in.swiggy.android.base.h b;

    public /* synthetic */ e(in.swiggy.android.base.h hVar, int i2) {
        this.f58007a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        in.swiggy.android.mvvm.services.a aVar;
        ActiveConversationHalfFragment activeConversationHalfFragment;
        int i2 = this.f58007a;
        in.swiggy.android.base.h hVar = this.b;
        switch (i2) {
            case 0:
                return new f((i) hVar, 0);
            case 1:
                ((i) hVar).C0.setValue(null);
                return Unit.f87273a;
            case 2:
                ((i) hVar).C0.setValue(null);
                return Unit.f87273a;
            case 3:
                ((i) hVar).C0.setValue(null);
                return Unit.f87273a;
            case 4:
                return new h((i) hVar);
            case 5:
                q0 q0Var = ((i) hVar).Y1;
                q0Var.getClass();
                q0Var.l(null, "");
                return Unit.f87273a;
            case 6:
                i iVar = (i) hVar;
                in.swiggy.android.viewmodelfactoryutils.error.l lVar = new in.swiggy.android.viewmodelfactoryutils.error.l("", new e(iVar, 10), new e(iVar, 11));
                dagger.a aVar2 = iVar.b2;
                if (aVar2 != null) {
                    ((dagger.b) aVar2.get()).injectMembers(lVar);
                    return lVar;
                }
                Intrinsics.l("toingErrorVmFactoryMembersInjector");
                throw null;
            case 7:
                i iVar2 = (i) hVar;
                in.swiggy.android.viewmodelfactoryutils.error.l lVar2 = new in.swiggy.android.viewmodelfactoryutils.error.l("", new e(iVar2, 8), new e(iVar2, 9));
                dagger.a aVar3 = iVar2.b2;
                if (aVar3 != null) {
                    ((dagger.b) aVar3.get()).injectMembers(lVar2);
                    return lVar2;
                }
                Intrinsics.l("toingErrorVmFactoryMembersInjector");
                throw null;
            case 8:
                return ((i) hVar).W;
            case 9:
                ((i) hVar).D.G();
                return Unit.f87273a;
            case 10:
                return ((i) hVar).W;
            case 11:
                ((i) hVar).v4();
                return Unit.f87273a;
            default:
                l lVar3 = (l) hVar;
                in.swiggy.android.mvvm.services.a aVar4 = lVar3.B;
                in.swiggy.android.tejas.feature.chathead.models.c cVar = lVar3.v;
                if (aVar4 != null) {
                    lVar3.b4().d(lVar3.b4().t("floating-chat", "click-floating-chat", cVar.getId(), 9999));
                    MutableLiveData mutableLiveData = in.swiggy.android.feature.chatbubble.a.f47849a;
                    in.swiggy.android.feature.chatbubble.a.f(System.currentTimeMillis(), cVar.getId(), true);
                    String id = cVar.getId();
                    if (id != null && (type = cVar.getType()) != null && (aVar = lVar3.B) != null && (activeConversationHalfFragment = aVar.f57902e) != null) {
                        FragmentActivity activity = activeConversationHalfFragment.getActivity();
                        if (activity != null) {
                            in.swiggy.android.commoninterfaces.l lVar4 = aVar.f57903f;
                            if (lVar4 == null) {
                                Intrinsics.l("webConstants");
                                throw null;
                            }
                            LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.p(((in.swiggy.android.feature.web.a) lVar4).n, type, RemoteSettings.FORWARD_SLASH_STRING, id), false, 0, null, null, null, false, null, 254, null);
                            int requestCode = lynxData.getRequestCode();
                            Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
                            intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                            if (requestCode == -9) {
                                activity.startActivity(intent, null);
                            } else {
                                activity.startActivityForResult(intent, requestCode, null);
                            }
                        }
                        activeConversationHalfFragment.X.finish();
                    }
                }
                return Unit.f87273a;
        }
    }
}

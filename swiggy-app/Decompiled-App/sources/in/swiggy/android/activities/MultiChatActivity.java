package in.swiggy.android.activities;

import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/activities/MultiChatActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiChatActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int D = 0;
    public in.swiggy.android.mvvm.viewmodels.account.m A;
    public in.swiggy.android.activityservices.impl.d B;
    public in.swiggy.android.feature.chatbubble.v2.manager.f C;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.B == null) {
                this.B = new in.swiggy.android.activityservices.impl.d(this);
            }
            in.swiggy.android.activityservices.impl.d dVar = this.B;
            dVar.getClass();
            in.swiggy.android.feature.chatbubble.v2.manager.f fVar = this.C;
            if (fVar == null) {
                Intrinsics.l("chatConversationsManager");
                throw null;
            }
            this.A = new in.swiggy.android.mvvm.viewmodels.account.m(dVar, fVar);
        }
        in.swiggy.android.mvvm.viewmodels.account.m mVar = this.A;
        mVar.getClass();
        return mVar;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.commonapp.i.activity_multichat_conversations;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.DEFAULT;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("MultiChatActivity");
    }
}

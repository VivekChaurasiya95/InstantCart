package in.swiggy.android.dochatbot.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.q1;
import com.facebook.appevents.cloudbridge.c;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.deeplinks.processor.ChatBotScreenLinkProcessor;
import in.swiggy.android.dochatbot.d;
import in.swiggy.android.dochatbot.e;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.dochatbot.viewmodels.k;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dochatbot/ui/ChatBotScreenActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/dochatbot/viewmodels/k;", "Lin/swiggy/android/dochatbot/databinding/a;", "<init>", "()V", "do-chat-bot"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatBotScreenActivity extends BaseMvvmActivity<k, in.swiggy.android.dochatbot.databinding.a> {
    public ChatBotScreenActivity() {
        super(e.activity_zeus_screen, q.a(k.class));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        com.facebook.appevents.internal.e.E(this, ((in.swiggy.android.dochatbot.databinding.a) C0()).f10142e);
        super.onBackPressed();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        c m2Var;
        c m2Var2;
        super.onCreate(bundle);
        com.facebook.appevents.c.b0(getWindow(), false);
        getWindow().setNavigationBarColor(0);
        getWindow().setStatusBarColor(0);
        Window window = getWindow();
        v vVar = new v(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.Z(false);
        Window window2 = getWindow();
        v vVar2 = new v(getWindow().getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            m2Var2 = new o2(window2, vVar2);
        } else if (i3 >= 30) {
            m2Var2 = new n2(window2, vVar2);
        } else {
            m2Var2 = i3 >= 26 ? new m2(window2, vVar2) : new l2(window2, vVar2);
        }
        m2Var2.Y(false);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
            getWindow().setNavigationBarColor(-16777216);
            getWindow().setNavigationBarDividerColor(0);
        }
        if (bundle == null) {
            AIBotParams aIBotParams = (AIBotParams) getIntent().getParcelableExtra(ChatBotScreenLinkProcessor.AI_BOT_PARAMS);
            ChatBotScreenFragment chatBotScreenFragment = new ChatBotScreenFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable(ChatBotScreenLinkProcessor.AI_BOT_PARAMS, aIBotParams);
            chatBotScreenFragment.setArguments(bundle2);
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.g(d.root_frame_layout, chatBotScreenFragment, null, 1);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        }
    }
}

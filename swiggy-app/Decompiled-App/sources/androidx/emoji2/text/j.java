package androidx.emoji2.text;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10580a = 0;
    public final /* synthetic */ Object b;

    public j(EmojiCompatInitializer emojiCompatInitializer, Lifecycle lifecycle) {
        this.b = lifecycle;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        int i2 = this.f10580a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                (Build.VERSION.SDK_INT >= 28 ? b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new m(0), 500L);
                ((Lifecycle) obj).removeObserver(this);
                break;
            default:
                lifecycleOwner.getClass();
                int i3 = VoucherDetailCardFragment.c2;
                ((VoucherDetailCardFragment) obj).N1();
                break;
        }
    }

    public j(VoucherDetailCardFragment voucherDetailCardFragment) {
        this.b = voucherDetailCardFragment;
    }
}

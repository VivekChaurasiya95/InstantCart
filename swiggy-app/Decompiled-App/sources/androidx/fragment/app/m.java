package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10747a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i2) {
        this.f10747a = i2;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f10747a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                DialogFragment dialogFragment = (DialogFragment) obj;
                if (dialogFragment.mDialog != null) {
                    dialogFragment.onDismiss(dialogFragment.mDialog);
                }
                break;
            default:
                ((com.wibmo.threeds2.sdk.ui.m) obj).r = true;
                break;
        }
    }
}

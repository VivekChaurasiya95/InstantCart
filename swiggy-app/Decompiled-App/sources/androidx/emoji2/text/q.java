package androidx.emoji2.text;

import android.os.IInterface;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements o, androidx.work.multiprocess.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10587a;

    public /* synthetic */ q(String str) {
        this.f10587a = str;
    }

    @Override // androidx.work.multiprocess.l
    public void a(IInterface iInterface, androidx.work.multiprocess.m mVar) {
        ((androidx.work.multiprocess.e) iInterface).w0(this.f10587a, mVar);
    }

    @Override // androidx.emoji2.text.o
    public boolean b(CharSequence charSequence, int i2, int i3, w wVar) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f10587a)) {
            return true;
        }
        wVar.f10603c = (wVar.f10603c & 3) | 4;
        return false;
    }

    @Override // androidx.emoji2.text.o
    public Object getResult() {
        return this;
    }
}

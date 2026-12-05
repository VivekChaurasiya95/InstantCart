package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputContentInfo f9924a;

    public e(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f9924a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // androidx.core.view.inputmethod.f
    public final ClipDescription b() {
        return this.f9924a.getDescription();
    }

    @Override // androidx.core.view.inputmethod.f
    public final Object f() {
        return this.f9924a;
    }

    @Override // androidx.core.view.inputmethod.f
    public final Uri i() {
        return this.f9924a.getContentUri();
    }

    @Override // androidx.core.view.inputmethod.f
    public final void j() {
        this.f9924a.requestPermission();
    }

    @Override // androidx.core.view.inputmethod.f
    public final Uri k() {
        return this.f9924a.getLinkUri();
    }

    public e(Object obj) {
        this.f9924a = (InputContentInfo) obj;
    }
}

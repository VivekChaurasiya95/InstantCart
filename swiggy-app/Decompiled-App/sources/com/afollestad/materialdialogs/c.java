package com.afollestad.materialdialogs;

import com.afollestad.materialdialogs.internal.button.DialogActionButton;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13904a;
    public final /* synthetic */ DialogActionButton b;

    public /* synthetic */ c(DialogActionButton dialogActionButton, int i2) {
        this.f13904a = i2;
        this.b = dialogActionButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f13904a;
        DialogActionButton dialogActionButton = this.b;
        switch (i2) {
            case 0:
                dialogActionButton.requestFocus();
                break;
            default:
                dialogActionButton.requestFocus();
                break;
        }
    }
}

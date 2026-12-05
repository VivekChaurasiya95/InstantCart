package com.phonepe.intent.sdk.ui;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25395a;
    public final /* synthetic */ TransactionActivity b;

    public /* synthetic */ b(TransactionActivity transactionActivity, int i2) {
        this.f25395a = i2;
        this.b = transactionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3 = this.f25395a;
        TransactionActivity transactionActivity = this.b;
        switch (i3) {
            case 0:
                transactionActivity.chmha(dialogInterface, i2);
                break;
            case 1:
                transactionActivity.jmjou(dialogInterface, i2);
                break;
            case 2:
                transactionActivity.irjuc(dialogInterface, i2);
                break;
            default:
                transactionActivity.cqqlq(dialogInterface, i2);
                break;
        }
    }
}

package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends g {
    @Override // com.google.android.play.core.appupdate.g
    public final void d(Bundle bundle) {
        super.d(bundle);
        int i2 = bundle.getInt("error.code", -2);
        com.google.android.gms.tasks.i iVar = this.f22629c;
        if (i2 != 0) {
            iVar.c(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            iVar.d(null);
        }
    }
}

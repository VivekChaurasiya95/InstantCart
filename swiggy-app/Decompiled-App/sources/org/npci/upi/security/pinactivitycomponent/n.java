package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes8.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f90701a;

    public n(Context context) {
        this.f90701a = context.getSharedPreferences(CLConstants.MESSAGE_SHARED_PREFERENCE_NAME, 0);
    }

    public void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f90701a.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public String b(String str, String str2) {
        return this.f90701a.getString(str, str2);
    }
}

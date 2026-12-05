package com.google.android.gms.internal.time;

import androidx.annotation.NonNull;
import com.bumptech.glide.d;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.q;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzca {
    @NonNull
    public static Task zza(Task task) {
        if (!task.q()) {
            c.t("Task is not complete:".concat(String.valueOf(task)));
            return null;
        }
        if (task.r()) {
            c.t("Task is successful:".concat(String.valueOf(task)));
            return null;
        }
        if (!task.p()) {
            Exception excM = task.m();
            return excM != null ? d.I(excM) : d.I(new IllegalStateException("Task was not successful or canceled, but exception is null"));
        }
        q qVar = new q();
        qVar.x();
        return qVar;
    }
}

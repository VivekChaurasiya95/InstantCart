package com.moengage.core.internal.storage.providers;

import androidx.annotation.Keep;
import androidx.core.content.FileProvider;
import com.moengage.core.j;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moengage/core/internal/storage/providers/MoEngageFileProvider;", "Landroidx/core/content/FileProvider;", "<init>", "()V", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MoEngageFileProvider extends FileProvider {
    public MoEngageFileProvider() {
        super(j.moengage_file_path);
    }
}

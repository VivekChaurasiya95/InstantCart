package androidx.datastore.preferences.core;

import androidx.datastore.core.m;
import androidx.work.impl.model.p;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static c a(androidx.datastore.core.handlers.a aVar, List list, d0 d0Var, final Function0 function0) {
        list.getClass();
        d0Var.getClass();
        return new c(new c(androidx.datastore.core.g.a(new m(new Function0<File>() { // from class: androidx.datastore.preferences.core.PreferenceDataStoreFactory$create$delegate$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                File file = (File) function0.invoke();
                file.getClass();
                String name = file.getName();
                name.getClass();
                if (!StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, name, "").equals("preferences_pb")) {
                    p.h(file, "File extension for file: ", " does not match required extension for Preferences file: preferences_pb");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            }
        }), aVar, list, d0Var)));
    }
}

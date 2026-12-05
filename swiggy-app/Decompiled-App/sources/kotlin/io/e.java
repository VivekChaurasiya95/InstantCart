package kotlin.io;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends b {
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f87393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f87395e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, File file) {
        super(file);
        file.getClass();
        this.f87395e = gVar;
    }

    @Override // kotlin.io.h
    public final File a() {
        Function2 function2;
        i iVar = this.f87395e.f87407d;
        boolean z = this.b;
        File file = this.f87408a;
        if (z) {
            File[] fileArr = this.f87393c;
            if (fileArr == null || this.f87394d < fileArr.length) {
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.f87393c = fileArrListFiles;
                    if (fileArrListFiles == null && (function2 = iVar.f87412e) != null) {
                        File file2 = this.f87408a;
                        function2.invoke(file2, new AccessDeniedException(file2, null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.f87393c;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        Function1 function1 = iVar.f87411d;
                        if (function1 != null) {
                            function1.invoke(file);
                        }
                    }
                }
                File[] fileArr3 = this.f87393c;
                fileArr3.getClass();
                int i2 = this.f87394d;
                this.f87394d = i2 + 1;
                return fileArr3[i2];
            }
            Function1 function3 = iVar.f87411d;
            if (function3 != null) {
                function3.invoke(file);
                return null;
            }
        } else {
            Function1 function4 = iVar.f87410c;
            if (function4 == null || ((Boolean) function4.invoke(file)).booleanValue()) {
                this.b = true;
                return file;
            }
        }
        return null;
    }
}

package kotlin.io;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends b {
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f87389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f87391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f87392f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, File file) {
        super(file);
        file.getClass();
        this.f87392f = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    @Override // kotlin.io.h
    public final File a() {
        File[] fileArr;
        Function1 function1;
        i iVar = this.f87392f.f87407d;
        boolean z = this.f87391e;
        File file = this.f87408a;
        if (z || this.f87389c != null) {
            fileArr = this.f87389c;
            if (fileArr == null && this.f87390d < fileArr.length) {
                fileArr.getClass();
                int i2 = this.f87390d;
                this.f87390d = i2 + 1;
                return fileArr[i2];
            }
            if (!this.b) {
                this.b = true;
                return file;
            }
            function1 = iVar.f87411d;
            if (function1 != null) {
                function1.invoke(file);
            }
        } else {
            Function1 function2 = iVar.f87410c;
            if (function2 == null || ((Boolean) function2.invoke(file)).booleanValue()) {
                File[] fileArrListFiles = file.listFiles();
                this.f87389c = fileArrListFiles;
                if (fileArrListFiles == null) {
                    Function2 function3 = iVar.f87412e;
                    if (function3 != null) {
                        File file2 = this.f87408a;
                        function3.invoke(file2, new AccessDeniedException(file2, null, "Cannot list files in a directory", 2, null));
                    }
                    this.f87391e = true;
                }
                fileArr = this.f87389c;
                if (fileArr == null) {
                }
                if (!this.b) {
                    this.b = true;
                    return file;
                }
                function1 = iVar.f87411d;
                if (function1 != null) {
                    function1.invoke(file);
                }
            }
        }
        return null;
    }
}

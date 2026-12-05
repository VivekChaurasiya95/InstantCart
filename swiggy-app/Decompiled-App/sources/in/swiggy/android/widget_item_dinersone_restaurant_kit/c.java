package in.swiggy.android.widget_item_dinersone_restaurant_kit;

import android.view.View;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.lifecycle.MediatorLiveData;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widgetitem.dishfirst.m;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;
import io.reactivex.k;
import io.reactivex.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.CharSequenceInputStream;
import org.apache.commons.io.input.SequenceReader;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.input.UncheckedFilterInputStream;
import org.apache.commons.io.input.UncheckedFilterReader;
import org.apache.commons.io.output.ThresholdingOutputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements io.reactivex.functions.b, x, com.airbnb.lottie.value.d, io.reactivex.functions.c, io.reactivex.functions.d, l, IOSupplier, IOTriFunction, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79357a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f79357a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f79357a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((b) obj2).invoke(obj);
                break;
            case 1:
                ((b) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.widgetitem.dishfirst.d) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.widget.searchsuggestion.nudge.compose.e) obj2).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.widgetitem.dishfirst.d) obj2).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.widget.searchsuggestion.nudge.compose.e) obj2).invoke(obj);
                break;
            case 6:
                ((a0) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.widget.searchsuggestion.nudge.compose.e) obj2).invoke(obj);
                break;
            case 8:
                ((m) obj2).invoke(obj);
                break;
            case 9:
                ((m) obj2).invoke(obj);
                break;
            case 10:
                ((m) obj2).invoke(obj);
                break;
            case 11:
                ((m) obj2).invoke(obj);
                break;
            case 12:
                ((m) obj2).invoke(obj);
                break;
            case 13:
                ((m) obj2).invoke(obj);
                break;
            case 14:
                ((a0) obj2).invoke(obj);
                break;
            default:
                ((in.swiggy.android.widget.searchsuggestion.nudge.compose.e) obj2).invoke(obj);
                break;
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) throws IOException {
        int i2;
        int i3 = this.f79357a;
        Object obj4 = this.b;
        switch (i3) {
            case 22:
                i2 = ((InputStream) obj4).read((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                break;
            default:
                i2 = ((RandomAccessFile) obj4).read((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                break;
        }
        return Integer.valueOf(i2);
    }

    @Override // io.reactivex.l
    public void d(k kVar) {
        MediatorLiveData mediatorLiveData = (MediatorLiveData) this.b;
        androidx.compose.runtime.livedata.a aVar = new androidx.compose.runtime.livedata.a(kVar, 6);
        mediatorLiveData.observeForever(aVar);
        kVar.a(new in.swiggy.swiggylytics.core.jobs.a(mediatorLiveData, aVar));
    }

    @Override // com.airbnb.lottie.value.d
    public Object e(com.airbnb.lottie.value.b bVar) {
        return (Integer) this.b;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        int i2 = this.f79357a;
        Object obj = this.b;
        switch (i2) {
            case 21:
                return ((URL) obj).openStream();
            case 22:
            case 23:
            case 24:
            default:
                return ((UncheckedFilterReader.Builder) obj).lambda$get$0();
            case 25:
                return ((CharSequenceInputStream.Builder) obj).lambda$get$0();
            case 26:
                return ((SequenceReader) obj).nextReader();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return ((UncheckedBufferedReader.Builder) obj).lambda$get$0();
            case 28:
                return ((UncheckedFilterInputStream.Builder) obj).lambda$get$0();
        }
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) this.b;
        int i2 = BalanceSummaryWidget.f82367f;
        view.getClass();
        balanceSummaryWidget.m();
        return k2Var;
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        in.swiggy.dls.do_component_kit.offerwidget.v1.b bVar = (in.swiggy.dls.do_component_kit.offerwidget.v1.b) this.b;
        obj.getClass();
        return ((Boolean) bVar.invoke(obj)).booleanValue();
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f79357a;
        Object obj2 = this.b;
        switch (i2) {
            case 18:
                obj.getClass();
                return (Integer) ((in.swiggy.dls.do_component_kit.offerwidget.v1.b) obj2).invoke(obj);
            default:
                return IOUtils.lambda$toByteArray$1((UnsynchronizedByteArrayOutputStream) obj2, (ThresholdingOutputStream) obj);
        }
    }
}

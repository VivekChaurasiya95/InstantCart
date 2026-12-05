package in.swiggy.android.mvvm.viewmodels.address;

import android.media.MediaPlayer;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.w;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58053a;
    public final /* synthetic */ k b;

    public /* synthetic */ j(k kVar, int i2) {
        this.f58053a = i2;
        this.b = kVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        String string;
        int i2 = this.f58053a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                File file = new File(kVar.S3());
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    bufferedInputStream.read(bArr, 0, length);
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    w.l("VoiceDirectionsUtils", e2.getCause());
                }
                if (length != 0) {
                    kVar.y.f(bArr);
                    break;
                }
                break;
            case 1:
                ObservableField observableField = kVar.x;
                int i3 = kVar.F;
                kVar.F = i3 + 1;
                StringBuilder sb = new StringBuilder();
                in.swiggy.android.mvvm.services.k kVar2 = kVar.f58056f;
                sb.append(kVar2.getString(m.string_00));
                if (i3 == 60) {
                    string = kVar2.getString(m.default_file_duration_string);
                } else {
                    if (i3 < 10) {
                        sb.append(kVar2.getString(m.string_0));
                        sb.append(i3);
                    } else {
                        sb.append(i3);
                    }
                    string = sb.toString();
                }
                observableField.f(string);
                break;
            default:
                MediaPlayer mediaPlayer = kVar.C;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    ObservableField observableField2 = kVar.x;
                    MediaPlayer mediaPlayer2 = kVar.C;
                    mediaPlayer2.getClass();
                    long currentPosition = mediaPlayer2.getCurrentPosition();
                    StringBuffer stringBuffer = new StringBuffer();
                    long j2 = currentPosition % 3600000;
                    stringBuffer.append(String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (j2 / 60000))}, 1)));
                    stringBuffer.append(":");
                    stringBuffer.append(String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) ((j2 % 60000) / 1000))}, 1)));
                    String string2 = stringBuffer.toString();
                    string2.getClass();
                    observableField2.f(string2);
                    ObservableFloat observableFloat = kVar.A;
                    MediaPlayer mediaPlayer3 = kVar.C;
                    mediaPlayer3.getClass();
                    observableFloat.f(mediaPlayer3.getCurrentPosition());
                    break;
                }
                break;
        }
    }
}

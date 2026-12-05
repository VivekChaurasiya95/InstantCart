package in.swiggy.dls.componentkit.reels;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f81692a;

    public j(e eVar) {
        this.f81692a = eVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.f81692a.s.invoke();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        e eVar = this.f81692a;
        if (seekBar != null) {
            eVar.r.invoke(Integer.valueOf(seekBar.getProgress()));
        }
        eVar.t.invoke();
    }
}

import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'com.comsertelec.app',
  appName: 'comsertelec',
  webDir: 'www',
  backgroundColor: '#ffffff',
  server: {
    url: 'https://comsertelec-dev-ed.develop.my.site.com/comsertelec',
    cleartext: true
  },
  plugins: {
    SplashScreen: {
      launchShowDuration: 3000,
      launchAutoHide: true,
      backgroundColor: '#ffffff'
    }
  }
};

export default config;

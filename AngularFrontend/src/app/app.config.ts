
import {ApplicationConfig, provideAppInitializer, inject, provideBrowserGlobalErrorListeners} from '@angular/core';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';

import { KeycloakService } from 'keycloak-angular';
import { routes } from './app.routes';

function initializeKeycloak() {
  const keycloak = inject(KeycloakService);

  return keycloak.init({
    config: {
      url: 'http://localhost:8084',
      realm: 'glsid-realme-enset',
      clientId: 'app-test'
    },
    initOptions: {
      onLoad: 'check-sso',
      silentCheckSsoRedirectUri:
        window.location.origin + '/assets/silent-check-sso.html'
    }
  });
}
export const appConfig: ApplicationConfig = {


  providers: [provideBrowserGlobalErrorListeners(), provideRouter(routes),

    provideHttpClient(),
    KeycloakService,

    provideAppInitializer(initializeKeycloak)],
};

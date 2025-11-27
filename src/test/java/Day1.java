

String mainWindow = driver.getWindowHandle();

for(String window : driver.getWindowHandles()) {

        if(!window.equals(mainWindow)) {

        driver.switchTo().window(window);

        driver.close();

    }

            }

            driver.switchTo().window(mainWindow);


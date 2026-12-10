import { execSync } from "node:child_process"
import fs from "node:fs"

let manifest = fs.readdirSync("src")
let cmdArr = []

for (let file of manifest) {
	cmdArr.push(`./src/${file}`)
}

let cmd = `javac -d ./bin ${cmdArr.join(' ')}`

execSync(cmd)
execSync("jar -cvf ./bin/catalib.jar -C ./bin .")